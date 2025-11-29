package cd;

import com.cloudinject.feature.ann.Dex2C;
import java.util.Hashtable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@Dex2C
/* renamed from: cd.̖̗̖̖̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22433 {

    /* renamed from: ̖̙̖̖̗̗̙  reason: not valid java name and contains not printable characters */
    private static C22433 f68072;

    /* renamed from: ̖̙̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    private AtomicBoolean f68073;

    /* renamed from: ̙̙̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    private AtomicInteger f68074;

    /* renamed from: ̗̗̙̖̙̗  reason: not valid java name and contains not printable characters */
    public static C22433 m72750() {
        if (f68072 == null) {
            f68072 = new C22433();
        }
        return f68072;
    }

    public void init() {
        if (this.f68073 == null) {
            this.f68073 = new AtomicBoolean(false);
        }
        if (this.f68074 == null) {
            this.f68074 = new AtomicInteger(0);
        }
        if (!this.f68073.getAndSet(true)) {
            C22401.m69559(C22400.f68053, new Hashtable(), new C22432(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Dex2C
    /* renamed from: ̗ */
    public void m69431(C22458 r3) {
        if (r3.m72789() != null) {
            C22431.m72747().m69437(r3.m72789());
        }
        if (r3.m72788() != null) {
            C22502.m72899().m69358(r3.m72788());
        }
        if (r3.m72784() != null) {
            C22500.m72896().m69359(r3.m72784());
        }
        if (r3.m72787() != null) {
            C22441.m72756().m69425(r3.m72787());
        }
        if (r3.m72783() != null) {
            C22493.m72888().m69382(r3.m72783());
        }
        if (r3.m72785() != null) {
            C22506.m72905().m69350(r3.m72785());
        }
    }
}
