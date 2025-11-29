package com.niming.weipa.p298ui.profile.profile_home;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageFragment3;
import com.wechat.gogogo_0423.R;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PersonalHomePageActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "fragment", "Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageFragment3;", "userCode", "", "videoInfo", "Lcom/niming/weipa/model/VideoInfo2;", "getViewRes", "", "inflaterFragment", "", "init", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onErrorClick", "v", "Landroid/view/View;", "showPersonHome", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity */
/* loaded from: classes2.dex */
public final class PersonalHomePageActivity extends BaseActivity {

    /* renamed from: a */
    public static final C6097a f31430a = new C6097a(null);

    /* renamed from: b */
    private PersonalHomePageFragment3 f31431b;

    /* renamed from: c */
    private VideoInfo2 f31432c;

    /* renamed from: d */
    private String f31433d;

    /* renamed from: e */
    private HashMap f31434e;

    /* renamed from: a */
    public View m8156a(int i) {
        if (this.f31434e == null) {
            this.f31434e = new HashMap();
        }
        View view = (View) this.f31434e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31434e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8157a() {
        HashMap hashMap = this.f31434e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_personal_home_page;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("VideoInfo2");
        if (serializableExtra != null) {
            if (serializableExtra != null) {
                this.f31432c = (VideoInfo2) serializableExtra;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
            }
        }
        String stringExtra = getIntent().getStringExtra("userCode");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f31433d = stringExtra;
        setTranslucentBar();
        m8155b();
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        super.onErrorClick(v);
        m8155b();
    }

    /* renamed from: b */
    private final void m8155b() {
        m8154c();
    }

    /* renamed from: c */
    private final void m8154c() {
        String str;
        VideoInfo2.UserBean user;
        VideoInfo2 videoInfo2 = this.f31432c;
        if (videoInfo2 == null) {
            str = this.f31433d;
            if (str == null) {
                str = "";
            }
        } else if (videoInfo2 == null || (user = videoInfo2.getUser()) == null || (str = user.getCode()) == null) {
            str = "";
        }
        this.f31431b = PersonalHomePageFragment3.C6117a.m8027a(PersonalHomePageFragment3.f31478j, str, false, 2, null);
        FragmentTransaction a = getSupportFragmentManager().mo37677a();
        PersonalHomePageFragment3 eVar = this.f31431b;
        if (eVar == null) {
            Intrinsics.throwNpe();
        }
        a.m37528a(R.id.flPersonalHomePage, eVar, Reflection.getOrCreateKotlinClass(PersonalHomePageFragment3.class).getSimpleName()).mo37503h();
    }

    /* compiled from: PersonalHomePageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageActivity$Companion;", "", "()V", "startIntent", "", "context", "Landroid/content/Context;", "videoInfo", "Lcom/niming/weipa/model/VideoInfo2;", "userCode", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6097a {
        private C6097a() {
        }

        public /* synthetic */ C6097a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m8153a(@NotNull Context context, @Nullable VideoInfo2 videoInfo2) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, PersonalHomePageActivity.class);
            intent.putExtra("VideoInfo2", videoInfo2);
            intent.setFlags(335544320);
            context.startActivity(intent);
        }

        /* renamed from: a */
        public final void m8152a(@NotNull Context context, @Nullable String str) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, PersonalHomePageActivity.class);
            intent.putExtra("userCode", str);
            intent.setFlags(335544320);
            context.startActivity(intent);
        }
    }
}
