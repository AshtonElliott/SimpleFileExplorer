Get-Date

$folder = "t-01"

Get-ChildItem $folder | % { $_.Name,$_.Length -join ';' } | Out-File t-02\filesizes.txt

Pause