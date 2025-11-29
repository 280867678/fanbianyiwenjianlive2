package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.C3438a0;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class UtilsTransActivity extends AppCompatActivity {

    /* renamed from: t */
    private static final Map<UtilsTransActivity, AbstractC3436a> f13880t = new HashMap();

    /* renamed from: com.blankj.utilcode.util.UtilsTransActivity$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3436a implements Serializable {
        /* renamed from: a */
        public boolean mo15168a(UtilsTransActivity utilsTransActivity, MotionEvent motionEvent) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            return false;
        }

        /* renamed from: b */
        public void mo15167b(UtilsTransActivity utilsTransActivity, int i, int i2, Intent intent) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: c */
        public void m15393c(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: d */
        public void mo15166d(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: e */
        public void mo15165e(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: f */
        public void m15392f(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: g */
        public void mo15164g(UtilsTransActivity utilsTransActivity, int i, String[] strArr, int[] iArr) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            Objects.requireNonNull(strArr, "Argument 'permissions' of type String[] (#2 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            Objects.requireNonNull(iArr, "Argument 'grantResults' of type int[] (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: h */
        public void m15391h(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: i */
        public void m15390i(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: j */
        public void m15389j(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: k */
        public void m15388k(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: H0 */
    protected static void m15395H0(Activity activity, C3438a0.AbstractC3440b<Intent> abstractC3440b, AbstractC3436a abstractC3436a, Class<?> cls) {
        if (abstractC3436a == null) {
            return;
        }
        Intent intent = new Intent(C3438a0.m15386a(), cls);
        intent.putExtra("extra_delegate", abstractC3436a);
        if (abstractC3440b != null) {
            abstractC3440b.mo15160a(intent);
        }
        if (activity != null) {
            activity.startActivity(intent);
            return;
        }
        intent.addFlags(268435456);
        C3438a0.m15386a().startActivity(intent);
    }

    /* renamed from: I0 */
    public static void m15394I0(C3438a0.AbstractC3440b<Intent> abstractC3440b, AbstractC3436a abstractC3436a) {
        m15395H0(null, abstractC3440b, abstractC3436a, UtilsTransActivity.class);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AbstractC3436a abstractC3436a = f13880t.get(this);
        if (abstractC3436a != null && abstractC3436a.mo15168a(this, motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        AbstractC3436a abstractC3436a = f13880t.get(this);
        if (abstractC3436a == null) {
            return;
        }
        abstractC3436a.mo15167b(this, i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(0, 0);
        Serializable serializableExtra = getIntent().getSerializableExtra("extra_delegate");
        if (!(serializableExtra instanceof AbstractC3436a)) {
            super.onCreate(bundle);
            finish();
            return;
        }
        AbstractC3436a abstractC3436a = (AbstractC3436a) serializableExtra;
        f13880t.put(this, abstractC3436a);
        abstractC3436a.m15393c(this, bundle);
        super.onCreate(bundle);
        abstractC3436a.mo15166d(this, bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Map<UtilsTransActivity, AbstractC3436a> map = f13880t;
        AbstractC3436a abstractC3436a = map.get(this);
        if (abstractC3436a == null) {
            return;
        }
        abstractC3436a.mo15165e(this);
        map.remove(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
        AbstractC3436a abstractC3436a = f13880t.get(this);
        if (abstractC3436a == null) {
            return;
        }
        abstractC3436a.m15392f(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.C0433a.AbstractC0436c
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Objects.requireNonNull(strArr, "Argument 'permissions' of type String[] (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        Objects.requireNonNull(iArr, "Argument 'grantResults' of type int[] (#2 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        super.onRequestPermissionsResult(i, strArr, iArr);
        AbstractC3436a abstractC3436a = f13880t.get(this);
        if (abstractC3436a == null) {
            return;
        }
        abstractC3436a.mo15164g(this, i, strArr, iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        AbstractC3436a abstractC3436a = f13880t.get(this);
        if (abstractC3436a == null) {
            return;
        }
        abstractC3436a.m15391h(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        AbstractC3436a abstractC3436a = f13880t.get(this);
        if (abstractC3436a == null) {
            return;
        }
        abstractC3436a.m15390i(this, bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        AbstractC3436a abstractC3436a = f13880t.get(this);
        if (abstractC3436a == null) {
            return;
        }
        abstractC3436a.m15389j(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        AbstractC3436a abstractC3436a = f13880t.get(this);
        if (abstractC3436a == null) {
            return;
        }
        abstractC3436a.m15388k(this);
    }
}
