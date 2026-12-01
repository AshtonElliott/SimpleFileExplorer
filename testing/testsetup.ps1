# generate random number of files in a folder, and check that sfe can read the correct amount
$testfoldername = "testdirectory"

# check for and delete old testfolder
if (Test-Path $testfoldername) {
	Remove-Item -Recurse -Confirm -Path $testfoldername
}

New-Item -ItemType Directory -Force -Path $testfoldername\t-01
New-Item -ItemType Directory -Force -Path $testfoldername\t-02
New-Item -ItemType Directory -Force -Path $testfoldername\t-03

$RandomNumber = Get-Random -Minimum 6000 -Maximum 12000
$testkeyword = "BERT"

$i = 0
$j = 0
while ($i -lt $RandomNumber) {
	$filpath = "$testfoldername\t-01\file-$i.txt" 
	
	Get-Random -Minimum 1 | Out-File -FilePath "$filpath" -Encoding UTF8
	
	$filname = (Get-Item $filpath).Name
	$filsize = (Get-Item $filpath).Length

	Add-Content $testfoldername\t-02\filesizes.txt -Value "$filname - $filsize" # T-02 : Record filesizes for each generated file

	if ($i % 1000 -eq 0) {
		Write-Host "Created $i files..."
		Write-Host "Adding keyword file..."
		Out-File -FilePath "$testfoldername\t-01\$testkeyword-$j.txt" -Encoding UTF8
		$j++
		# Pause
	}

	$i++
}

$i | Out-File -FilePath "$testfoldername\t-01\filecount.txt" # T-01 : Record count of files generated

$j | Out-File -Filepath "$testfoldername\t-03\testfilecount.txt" # T-04 : Record amount of "test" keyword files generated