package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.C3347a0;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class UtilsTransActivity extends AppCompatActivity {

    /* renamed from: t */
    private static final Map<UtilsTransActivity, AbstractC3345a> f13701t = new HashMap();

    /* renamed from: com.blankj.utilcode.util.UtilsTransActivity$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3345a implements Serializable {
        /* renamed from: a */
        public boolean mo12597a(UtilsTransActivity utilsTransActivity, MotionEvent motionEvent) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            return false;
        }

        /* renamed from: b */
        public void mo12598b(UtilsTransActivity utilsTransActivity, int i, int i2, Intent intent) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: c */
        public void mo12599c(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: d */
        public void mo12600d(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: e */
        public void mo12601e(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: f */
        public void mo12602f(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: g */
        public void mo12603g(UtilsTransActivity utilsTransActivity, int i, String[] strArr, int[] iArr) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            Objects.requireNonNull(strArr, "Argument 'permissions' of type String[] (#2 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            Objects.requireNonNull(iArr, "Argument 'grantResults' of type int[] (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: h */
        public void mo12604h(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: i */
        public void mo12605i(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: j */
        public void mo12606j(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        /* renamed from: k */
        public void mo12607k(UtilsTransActivity utilsTransActivity) {
            Objects.requireNonNull(utilsTransActivity, "Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: x0 */
    protected static void m15333x0(Activity activity, C3347a0.AbstractC3349b<Intent> abstractC3349b, AbstractC3345a abstractC3345a, Class<?> cls) {
        if (abstractC3345a == null) {
            return;
        }
        Intent intent = new Intent(C3347a0.m15347a(), cls);
        intent.putExtra("extra_delegate", abstractC3345a);
        if (abstractC3349b != null) {
            abstractC3349b.mo12614a(intent);
        }
        if (activity != null) {
            activity.startActivity(intent);
            return;
        }
        intent.addFlags(268435456);
        C3347a0.m15347a().startActivity(intent);
    }

    /* renamed from: y0 */
    public static void m15334y0(C3347a0.AbstractC3349b<Intent> abstractC3349b, AbstractC3345a abstractC3345a) {
        m15333x0(null, abstractC3349b, abstractC3345a, UtilsTransActivity.class);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AbstractC3345a abstractC3345a = f13701t.get(this);
        if (abstractC3345a != null && abstractC3345a.mo12597a(this, motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        AbstractC3345a abstractC3345a = f13701t.get(this);
        if (abstractC3345a == null) {
            return;
        }
        abstractC3345a.mo12598b(this, i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(0, 0);
        Serializable serializableExtra = getIntent().getSerializableExtra("extra_delegate");
        if (!(serializableExtra instanceof AbstractC3345a)) {
            super.onCreate(bundle);
            finish();
            return;
        }
        AbstractC3345a abstractC3345a = (AbstractC3345a) serializableExtra;
        f13701t.put(this, abstractC3345a);
        abstractC3345a.mo12599c(this, bundle);
        super.onCreate(bundle);
        abstractC3345a.mo12600d(this, bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Map<UtilsTransActivity, AbstractC3345a> map = f13701t;
        AbstractC3345a abstractC3345a = map.get(this);
        if (abstractC3345a == null) {
            return;
        }
        abstractC3345a.mo12601e(this);
        map.remove(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
        AbstractC3345a abstractC3345a = f13701t.get(this);
        if (abstractC3345a == null) {
            return;
        }
        abstractC3345a.mo12602f(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.C0422a.AbstractC0425c
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Objects.requireNonNull(strArr, "Argument 'permissions' of type String[] (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        Objects.requireNonNull(iArr, "Argument 'grantResults' of type int[] (#2 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        super.onRequestPermissionsResult(i, strArr, iArr);
        AbstractC3345a abstractC3345a = f13701t.get(this);
        if (abstractC3345a == null) {
            return;
        }
        abstractC3345a.mo12603g(this, i, strArr, iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        AbstractC3345a abstractC3345a = f13701t.get(this);
        if (abstractC3345a == null) {
            return;
        }
        abstractC3345a.mo12604h(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        AbstractC3345a abstractC3345a = f13701t.get(this);
        if (abstractC3345a == null) {
            return;
        }
        abstractC3345a.mo12605i(this, bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        AbstractC3345a abstractC3345a = f13701t.get(this);
        if (abstractC3345a == null) {
            return;
        }
        abstractC3345a.mo12606j(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        AbstractC3345a abstractC3345a = f13701t.get(this);
        if (abstractC3345a == null) {
            return;
        }
        abstractC3345a.mo12607k(this);
    }
}
