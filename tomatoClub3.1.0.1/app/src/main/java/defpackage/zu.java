package defpackage;

/* compiled from: IDanmakuView.java */
/* renamed from: zu  reason: default package */
/* loaded from: classes2.dex */
public interface zu {

    /* compiled from: IDanmakuView.java */
    /* renamed from: zu$a */
    /* loaded from: classes2.dex */
    public interface a {
        boolean a(ov ovVar);

        boolean a(zu zuVar);

        boolean b(ov ovVar);
    }

    ov getCurrentVisibleDanmakus();

    a getOnDanmakuClickListener();

    float getXOff();

    float getYOff();

    void setOnDanmakuClickListener(a aVar);
}
