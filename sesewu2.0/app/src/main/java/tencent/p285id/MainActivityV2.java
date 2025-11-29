package tencent.p285id;

import android.content.Intent;
import android.net.Uri;
import java.util.List;
import tencent.p645u1.Closure;

/* renamed from: tencent.id.s */
/* loaded from: classes.dex */
public final class MainActivityV2 implements Closure {

    /* renamed from: a */
    public final /* synthetic */ List<String> f10835a;
    public final /* synthetic */ com.qq.ssw.v2.main.MainActivityV2 this$0;

    public MainActivityV2(com.qq.ssw.v2.main.MainActivityV2 mainActivityV2, List<String> list) {
        this.this$0 = mainActivityV2;
        this.f10835a = list;
    }

    @Override // tencent.p645u1.Closure
    /* renamed from: a */
    public void mo1747a() {
        com.qq.ssw.v2.main.MainActivityV2 mainActivityV2 = this.this$0;
        Intent intent = new Intent("android.intent.action.DELETE");
        intent.setData(Uri.parse("package:" + this.f10835a.get(0)));
        intent.addFlags(268435456);
        mainActivityV2.startActivity(intent);
    }
}
