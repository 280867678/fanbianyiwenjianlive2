package co.tinode.tinodesdk.model;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class MsgClientHi implements Serializable {
    public String dev;

    /* renamed from: id */
    public String f3976id;
    public String lang;

    /* renamed from: ua */
    public String f3977ua;
    public String ver;

    public MsgClientHi(String str, String str2, String str3, String str4, String str5) {
        this.f3976id = str;
        this.ver = str2;
        this.f3977ua = str3;
        this.dev = str4;
        this.lang = str5;
    }
}
