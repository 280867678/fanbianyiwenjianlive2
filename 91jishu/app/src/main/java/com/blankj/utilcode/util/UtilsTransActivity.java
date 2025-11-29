package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.C3365a0;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class UtilsTransActivity extends AppCompatActivity {

    /* renamed from: t */
    private static final Map<UtilsTransActivity, AbstractC3363a> f13707t = new HashMap();

    /* renamed from: com.blankj.utilcode.util.UtilsTransActivity$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3363a implements Serializable {
        /* renamed from: a */
        public boolean mo14257a(UtilsTransActivity utilsTransActivity, MotionEvent motionEvent) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            return false;
        }

        /* renamed from: b */
        public void mo14256b(UtilsTransActivity utilsTransActivity, int i, int i2, Intent intent) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: c */
        public void m14483c(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: d */
        public void mo14255d(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: e */
        public void mo14254e(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: f */
        public void m14482f(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: g */
        public void mo14253g(UtilsTransActivity utilsTransActivity, int i, String[] strArr, int[] iArr) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            Objects.requireNonNull(strArr, "Argument 'permissions' of type String[] (#2 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            Objects.requireNonNull(iArr, "Argument 'grantResults' of type int[] (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: h */
        public void m14481h(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: i */
        public void m14480i(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: j */
        public void m14479j(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: k */
        public void m14478k(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: x0 */
    protected static void m14485x0(Activity activity, C3365a0.AbstractC3367b<Intent> abstractC3367b, AbstractC3363a abstractC3363a, Class<?> cls) {
        if (abstractC3363a == null) {
            return;
        }
        Intent intent = new Intent(C3365a0.m14476a(), cls);
        intent.putExtra("extra_delegate", abstractC3363a);
        if (abstractC3367b != null) {
            abstractC3367b.mo14249a(intent);
        }
        if (activity != null) {
            activity.startActivity(intent);
            return;
        }
        intent.addFlags(268435456);
        C3365a0.m14476a().startActivity(intent);
    }

    /* renamed from: y0 */
    public static void m14484y0(C3365a0.AbstractC3367b<Intent> abstractC3367b, AbstractC3363a abstractC3363a) {
        m14485x0(null, abstractC3367b, abstractC3363a, UtilsTransActivity.class);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AbstractC3363a abstractC3363a = f13707t.get(this);
        if (abstractC3363a != null && abstractC3363a.mo14257a(this, motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        AbstractC3363a abstractC3363a = f13707t.get(this);
        if (abstractC3363a == null) {
            return;
        }
        abstractC3363a.mo14256b(this, i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(0, 0);
        Serializable serializableExtra = getIntent().getSerializableExtra("extra_delegate");
        if (!(serializableExtra instanceof AbstractC3363a)) {
            super.onCreate(bundle);
            finish();
            return;
        }
        AbstractC3363a abstractC3363a = (AbstractC3363a) serializableExtra;
        f13707t.put(this, abstractC3363a);
        abstractC3363a.m14483c(this, bundle);
        super.onCreate(bundle);
        abstractC3363a.mo14255d(this, bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Map<UtilsTransActivity, AbstractC3363a> map = f13707t;
        AbstractC3363a abstractC3363a = map.get(this);
        if (abstractC3363a == null) {
            return;
        }
        abstractC3363a.mo14254e(this);
        map.remove(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
        AbstractC3363a abstractC3363a = f13707t.get(this);
        if (abstractC3363a == null) {
            return;
        }
        abstractC3363a.m14482f(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.C0433a.AbstractC0436c
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Objects.requireNonNull(strArr, "Argument 'permissions' of type String[] (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        Objects.requireNonNull(iArr, "Argument 'grantResults' of type int[] (#2 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        super.onRequestPermissionsResult(i, strArr, iArr);
        AbstractC3363a abstractC3363a = f13707t.get(this);
        if (abstractC3363a == null) {
            return;
        }
        abstractC3363a.mo14253g(this, i, strArr, iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        AbstractC3363a abstractC3363a = f13707t.get(this);
        if (abstractC3363a == null) {
            return;
        }
        abstractC3363a.m14481h(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        AbstractC3363a abstractC3363a = f13707t.get(this);
        if (abstractC3363a == null) {
            return;
        }
        abstractC3363a.m14480i(this, bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        AbstractC3363a abstractC3363a = f13707t.get(this);
        if (abstractC3363a == null) {
            return;
        }
        abstractC3363a.m14479j(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        AbstractC3363a abstractC3363a = f13707t.get(this);
        if (abstractC3363a == null) {
            return;
        }
        abstractC3363a.m14478k(this);
    }
}
