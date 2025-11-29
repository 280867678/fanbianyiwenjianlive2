package p007b.p023c.p024a.p025a;

import com.zzz.ipfssdk.callback.OnStateChangeListenner;
import com.zzz.ipfssdk.callback.exception.CodeState;
import p007b.p023c.p024a.C0730H;

/* renamed from: b.c.a.a.a */
public class C0749a implements OnStateChangeListenner {

    /* renamed from: a */
    public static C0749a f478a = new C0749a();

    /* renamed from: b */
    public CodeState f479b;

    /* renamed from: a */
    public static C0749a m517a() {
        return f478a;
    }

    @Override // com.zzz.ipfssdk.callback.OnStateChangeListenner
    public void onException(CodeState codeState) {
        if (codeState != null) {
            CodeState codeState2 = this.f479b;
            if (codeState2 == null || !codeState2.equal(codeState)) {
                if (!(C0730H.m414a().mo11493b() == null || codeState == null)) {
                    C0730H.m414a().mo11493b().onException(codeState);
                }
                this.f479b = codeState;
            }
        }
    }

    @Override // com.zzz.ipfssdk.callback.OnStateChangeListenner
    public void onIniting() {
        this.f479b = null;
        if (C0730H.m414a().mo11493b() != null) {
            C0730H.m414a().mo11493b().onIniting();
        }
    }

    @Override // com.zzz.ipfssdk.callback.OnStateChangeListenner
    public void onInitted() {
        if (C0730H.m414a().mo11493b() != null) {
            C0730H.m414a().mo11493b().onInitted();
        }
    }
}
