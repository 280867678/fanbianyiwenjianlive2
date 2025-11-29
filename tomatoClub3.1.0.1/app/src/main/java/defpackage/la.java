package defpackage;

/* compiled from: MultiplePulse.java */
/* renamed from: la  reason: default package */
/* loaded from: classes.dex */
public class la extends ea {
    @Override // defpackage.ea
    public void a(da... daVarArr) {
        int i = 0;
        while (i < daVarArr.length) {
            da daVar = daVarArr[i];
            i++;
            daVar.a(i * 200);
        }
    }

    @Override // defpackage.ea
    public da[] s() {
        return new da[]{new na(), new na(), new na()};
    }
}
