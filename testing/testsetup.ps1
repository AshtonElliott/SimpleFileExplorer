# generate random number of files in a folder, and check that sfe can read the correct amount
if (Test-Path t-01) {
	Remove-Item -Recurse -Confirm -Path t-01
}

if (Test-Path t-02) {
	Remove-Item -Recurse -Confirm -Path t-02
}

New-Item -ItemType Directory -Force -Path t-01
New-Item -ItemType Directory -Force -Path t-02

$RandomNumber = Get-Random -Minimum 6000 -Maximum 12000

$i = 0
$j = 0
while ($i -lt $RandomNumber) {
	$filpath = "t-01\file_$i.txt" 
	
	Get-Random -Minimum 1 | Out-File -FilePath "$filpath" -Encoding UTF8
	
	$filname = (Get-Item $filpath).Name
	$filsize = (Get-Item $filpath).Length

	Add-Content t-02\filesizes.txt -Value "$filname - $filsize" # T-02 : Record filesizes for each generated file

	if ($i % 1000 -eq 0) {
		Write-Host "Created $i files..."
		Out-File -FilePath "t-01\test_$j.txt" -Encoding UTF8
		$j++
		# Pause
	}

	$i++
}

$i | Out-File -FilePath "filecount.txt" # T-01 : Record count of files generated

$j | Out-File -Filepath "testfilecount.txt" # T-04 : Record amount of "test" keyword files generated