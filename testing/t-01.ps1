# generate random number of files in a folder, and check that sfe can read the correct amount
if (Test-Path t-01) {
	Remove-Item -Recurse -Confirm -Path t-01
}

New-Item -ItemType Directory -Force -Path t-01

$RandomNumber = Get-Random -Minimum 9000 -Maximum 12000

$i = 0
while ($i -lt $RandomNumber) {
	Get-Random -Minimum 1 | Out-File -FilePath "t-01\file_$i.txt" -Encoding UTF8

	if ($i % 1000 -eq 0) {
		Write-Host "Created $i files..."
		# Pause
	}

	$i++
}