package b.c.a.a;

import b.c.a.H;
import com.zzz.ipfssdk.callback.OnStateChangeListenner;
import com.zzz.ipfssdk.callback.exception.CodeState;

/* loaded from: classes2.dex */
public class a implements OnStateChangeListenner {

    /* renamed from: a  reason: collision with root package name */
    public static a f175a = new a();

    /* renamed from: b  reason: collision with root package name */
    public CodeState f176b;

    public static a a() {
        return f175a;
    }

    @Override // com.zzz.ipfssdk.callback.OnStateChangeListenner
    public void onException(CodeState codeState) {
        if (codeState != null) {
            CodeState codeState2 = this.f176b;
            if (codeState2 == null || !codeState2.equal(codeState)) {
                if (!(H.a().b() == null || codeState == null)) {
                    H.a().b().onException(codeState);
                }
                this.f176b = codeState;
            }
        }
    }

    @Override // com.zzz.ipfssdk.callback.OnStateChangeListenner
    public void onIniting() {
        this.f176b = null;
        if (H.a().b() != null) {
            H.a().b().onIniting();
        }
    }

    @Override // com.zzz.ipfssdk.callback.OnStateChangeListenner
    public void onInitted() {
        if (H.a().b() != null) {
            H.a().b().onInitted();
        }
    }
}
