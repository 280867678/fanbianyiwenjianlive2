package defpackage;

/* compiled from: MultiplePulseRing.java */
/* renamed from: ma  reason: default package */
/* loaded from: classes.dex */
public class ma extends ea {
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
        return new da[]{new oa(), new oa(), new oa()};
    }
}
