package com.limit.cache.p348ui.page.like;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0579r;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.p348ui.fragment.like.MyLikeShortPlayVideoFragment;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.like.MyLikeShortPlayActivity */
/* loaded from: classes.dex */
public final class MyLikeShortPlayActivity extends BaseActivity {

    /* renamed from: u */
    public static final C6011a f24330u = new C6011a(null);

    /* renamed from: com.limit.cache.ui.page.like.MyLikeShortPlayActivity$a */
    /* loaded from: classes.dex */
    public static final class C6011a {
        private C6011a() {
        }

        public /* synthetic */ C6011a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: Q0 */
    private final void m6712Q0() {
        Bundle extras = getIntent().getExtras();
        C7603l.m1982c(extras);
        MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment = new MyLikeShortPlayVideoFragment((List) extras.getSerializable("list"), getIntent().getIntExtra("index", 0), getIntent().getIntExtra("page", 1));
        AbstractC0579r m25198i = m25370m0().m25198i();
        C7603l.m1981d(m25198i, "supportFragmentManager.beginTransaction()");
        m25198i.m25098c(R.id.lly_my_like_play, myLikeShortPlayVideoFragment, MyLikeShortPlayVideoFragment.class.getSimpleName());
        m25198i.mo25093h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_like_play);
        m15552L0(findViewById(R.id.toolbar));
        m6712Q0();
    }
}
