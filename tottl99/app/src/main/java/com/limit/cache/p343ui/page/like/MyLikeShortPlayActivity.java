package com.limit.cache.p343ui.page.like;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0568r;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.p343ui.fragment.like.MyLikeShortPlayVideoFragment;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.like.MyLikeShortPlayActivity */
/* loaded from: classes.dex */
public final class MyLikeShortPlayActivity extends BaseActivity {

    /* renamed from: u */
    public static final C5729a f21595u = new C5729a(null);

    /* renamed from: com.limit.cache.ui.page.like.MyLikeShortPlayActivity$a */
    /* loaded from: classes.dex */
    public static final class C5729a {
        private C5729a() {
        }

        public /* synthetic */ C5729a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: G0 */
    private final void m25316G0() {
        Bundle extras = getIntent().getExtras();
        C7234l.m30615c(extras);
        MyLikeShortPlayVideoFragment myLikeShortPlayVideoFragment = new MyLikeShortPlayVideoFragment((List) extras.getSerializable("list"), getIntent().getIntExtra("index", 0), getIntent().getIntExtra("page", 1));
        AbstractC0568r mo3359i = mo3155c0().mo3359i();
        C7234l.m30616d(mo3359i, "supportFragmentManager.beginTransaction()");
        mo3359i.mo3470c(R.id.lly_my_like_play, myLikeShortPlayVideoFragment, MyLikeShortPlayVideoFragment.class.getSimpleName());
        mo3359i.mo3233h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_like_play);
        mo12187B0(findViewById(R.id.toolbar));
        m25316G0();
    }
}
