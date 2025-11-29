package cn.bertsir.zbar.Qr;

public class ScanResult {
    public String result;
    public String scanType;

    public String getResult() {
        return this.result;
    }

    public void setResult(String str) {
        this.result = str;
    }

    public String getScanType() {
        return this.scanType;
    }

    public void setScanType(String str) {
        this.scanType = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ScanResult{result='");
        stringBuilder.append(this.result);
        stringBuilder.append('\'');
        stringBuilder.append(", scanType='");
        stringBuilder.append(this.scanType);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
