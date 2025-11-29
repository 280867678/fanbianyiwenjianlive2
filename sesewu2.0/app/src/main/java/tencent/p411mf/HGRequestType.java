package tencent.p411mf;

/* renamed from: tencent.mf.a */
/* loaded from: classes.dex */
public enum HGRequestType {
    HG_GET("GET"),
    HG_POST("POST");
    
    private final String action;

    HGRequestType(String str) {
        this.action = str;
    }

    /* renamed from: a */
    public final String m7052a() {
        return this.action;
    }
}
