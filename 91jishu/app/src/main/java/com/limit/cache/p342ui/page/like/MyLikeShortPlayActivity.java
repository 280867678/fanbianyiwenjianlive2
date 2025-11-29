package com.limit.cache.p342ui.page.like;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0579r;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.p342ui.fragment.like.MyLikeShortPlayVideoFragment;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.like.MyLikeShortPlayActivity */
/* loaded from: classes.dex */
public final class MyLikeShortPlayActivity extends BaseActivity {

    /* renamed from: u */
    public static final C5755a f23747u = new C5755a(null);

    /* renamed from: com.limit.cache.ui.page.like.MyLikeShortPlayActivity$a */
    /* loaded from: classes.dex */
    public static final class C5755a {
        private C5755a() {
        }

        public /* synthetic */ C5755a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: G0 */
    private final void m6361G0() {
        Bundle extras = getIntent().getExtras();
        C7261l.m1865c(extras);
        MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment = new MyLikeShortPlayVideoFragment((List) extras.getSerializable("list"), getIntent().getIntExtra("index", 0), getIntent().getIntExtra("page", 1));
        AbstractC0579r m24163i = m24335c0().m24163i();
        C7261l.m1864d(m24163i, "supportFragmentManager.beginTransaction()");
        m24163i.m24063c(R.id.lly_my_like_play, myLikeShortPlayVideoFragment, MyLikeShortPlayVideoFragment.class.getSimpleName());
        m24163i.mo24058h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_like_play);
        m14616B0(findViewById(R.id.toolbar));
        m6361G0();
    }
}
