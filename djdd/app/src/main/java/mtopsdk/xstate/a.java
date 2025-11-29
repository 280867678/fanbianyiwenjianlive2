package mtopsdk.xstate;

/* compiled from: NetworkClassEnum.java */
/* loaded from: classes.dex */
public enum a {
    NET_WIFI("WIFI"),
    NET_2G("2G"),
    NET_3G("3G"),
    NET_4G("4G"),
    NET_UNKONWN("UNKONWN"),
    NET_NO("NET_NO"),
    NET_ETHERNET("NET_ETHERNET");
    

    /* renamed from: a  reason: collision with root package name */
    private String f12976a;

    a(String str) {
        this.f12976a = str;
    }

    public final String a() {
        return this.f12976a;
    }
}
