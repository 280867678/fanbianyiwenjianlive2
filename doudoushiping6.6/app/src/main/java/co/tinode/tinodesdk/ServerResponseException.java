package co.tinode.tinodesdk;

/* loaded from: classes3.dex */
public class ServerResponseException extends Exception {
    private int code;
    private String reason;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServerResponseException(int i, String str, String str2) {
        super(str);
        this.code = i;
        this.reason = str2;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage() + " (" + this.code + ")";
    }

    public int getCode() {
        return this.code;
    }

    public String getReason() {
        return this.reason;
    }
}
