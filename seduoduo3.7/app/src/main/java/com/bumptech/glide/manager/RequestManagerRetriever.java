package com.bumptech.glide.manager;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.GlideExperiments;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class RequestManagerRetriever implements Handler.Callback {

    /* renamed from: a */
    public static final RequestManagerFactory f12133a = new RequestManagerFactory() { // from class: com.bumptech.glide.manager.RequestManagerRetriever.1
        @Override // com.bumptech.glide.manager.RequestManagerRetriever.RequestManagerFactory
        @NonNull
        /* renamed from: a */
        public RequestManager mo32325a(@NonNull Glide glide, @NonNull Lifecycle lifecycle, @NonNull RequestManagerTreeNode requestManagerTreeNode, @NonNull Context context) {
            return new RequestManager(glide, lifecycle, requestManagerTreeNode, context);
        }
    };

    /* renamed from: b */
    public volatile RequestManager f12134b;

    /* renamed from: e */
    public final Handler f12137e;

    /* renamed from: f */
    public final RequestManagerFactory f12138f;

    /* renamed from: j */
    public final FrameWaiter f12142j;
    @VisibleForTesting

    /* renamed from: c */
    public final Map<FragmentManager, RequestManagerFragment> f12135c = new HashMap();
    @VisibleForTesting

    /* renamed from: d */
    public final Map<androidx.fragment.app.FragmentManager, SupportRequestManagerFragment> f12136d = new HashMap();

    /* renamed from: g */
    public final ArrayMap<View, Fragment> f12139g = new ArrayMap<>();

    /* renamed from: h */
    public final ArrayMap<View, android.app.Fragment> f12140h = new ArrayMap<>();

    /* renamed from: i */
    public final Bundle f12141i = new Bundle();

    /* loaded from: classes.dex */
    public interface RequestManagerFactory {
        @NonNull
        /* renamed from: a */
        RequestManager mo32325a(@NonNull Glide glide, @NonNull Lifecycle lifecycle, @NonNull RequestManagerTreeNode requestManagerTreeNode, @NonNull Context context);
    }

    public RequestManagerRetriever(@Nullable RequestManagerFactory requestManagerFactory, GlideExperiments glideExperiments) {
        this.f12138f = requestManagerFactory == null ? f12133a : requestManagerFactory;
        this.f12137e = new Handler(Looper.getMainLooper(), this);
        this.f12142j = m32331a(glideExperiments);
    }

    /* renamed from: a */
    public static FrameWaiter m32331a(GlideExperiments glideExperiments) {
        if (!HardwareConfigState.f11995b || !HardwareConfigState.f11994a) {
            return new DoNothingFirstFrameWaiter();
        }
        if (glideExperiments.m33185a(GlideBuilder.WaitForFramesAfterTrimMemory.class)) {
            return new FirstFrameAndAfterTrimMemoryWaiter();
        }
        return new FirstFrameWaiter();
    }

    /* renamed from: d */
    public static boolean m32326d(Context context) {
        Activity a = m32338a(context);
        return a == null || !a.isFinishing();
    }

    @NonNull
    /* renamed from: b */
    public RequestManager m32329b(@NonNull Context context) {
        if (context != null) {
            if (Util.m32053e() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    return m32334a((FragmentActivity) context);
                }
                if (context instanceof Activity) {
                    return m32330b((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return m32329b(contextWrapper.getBaseContext());
                    }
                }
            }
            return m32327c(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    @NonNull
    /* renamed from: c */
    public final RequestManager m32327c(@NonNull Context context) {
        if (this.f12134b == null) {
            synchronized (this) {
                if (this.f12134b == null) {
                    this.f12134b = this.f12138f.mo32325a(Glide.m33215a(context.getApplicationContext()), new ApplicationLifecycle(), new EmptyRequestManagerTreeNode(), context.getApplicationContext());
                }
            }
        }
        return this.f12134b;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        int i = message.what;
        Object obj2 = null;
        boolean z = true;
        if (i == 1) {
            obj2 = (FragmentManager) message.obj;
            obj = this.f12135c.remove(obj2);
        } else if (i != 2) {
            z = false;
            obj = null;
        } else {
            obj2 = (androidx.fragment.app.FragmentManager) message.obj;
            obj = this.f12136d.remove(obj2);
        }
        if (z && obj == null && Log.isLoggable("RMRetriever", 5)) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z;
    }

    @NonNull
    /* renamed from: a */
    public RequestManager m32334a(@NonNull FragmentActivity fragmentActivity) {
        if (Util.m32054d()) {
            return m32329b(fragmentActivity.getApplicationContext());
        }
        m32340a((Activity) fragmentActivity);
        this.f12142j.mo32355a(fragmentActivity);
        return m32336a(fragmentActivity, fragmentActivity.getSupportFragmentManager(), (Fragment) null, m32326d(fragmentActivity));
    }

    @NonNull
    @Deprecated
    /* renamed from: c */
    public RequestManagerFragment m32328c(Activity activity) {
        return m32339a(activity.getFragmentManager(), (android.app.Fragment) null);
    }

    @NonNull
    /* renamed from: b */
    public RequestManager m32330b(@NonNull Activity activity) {
        if (Util.m32054d()) {
            return m32329b(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return m32334a((FragmentActivity) activity);
        }
        m32340a(activity);
        this.f12142j.mo32355a(activity);
        return m32337a(activity, activity.getFragmentManager(), (android.app.Fragment) null, m32326d(activity));
    }

    @NonNull
    /* renamed from: a */
    public RequestManager m32335a(@NonNull Fragment fragment) {
        Preconditions.m32080a(fragment.m38707l(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (Util.m32054d()) {
            return m32329b(fragment.m38707l().getApplicationContext());
        }
        if (fragment.m38733e() != null) {
            this.f12142j.mo32355a(fragment.m38733e());
        }
        return m32336a(fragment.m38707l(), fragment.m38711k(), fragment, fragment.m38719ha());
    }

    @Nullable
    /* renamed from: a */
    public static Activity m32338a(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m32338a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @TargetApi(17)
    /* renamed from: a */
    public static void m32340a(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    @NonNull
    /* renamed from: a */
    public final RequestManagerFragment m32339a(@NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment) {
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (requestManagerFragment != null) {
            return requestManagerFragment;
        }
        RequestManagerFragment requestManagerFragment2 = this.f12135c.get(fragmentManager);
        if (requestManagerFragment2 != null) {
            return requestManagerFragment2;
        }
        RequestManagerFragment requestManagerFragment3 = new RequestManagerFragment();
        requestManagerFragment3.m32346b(fragment);
        this.f12135c.put(fragmentManager, requestManagerFragment3);
        fragmentManager.beginTransaction().add(requestManagerFragment3, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.f12137e.obtainMessage(1, fragmentManager).sendToTarget();
        return requestManagerFragment3;
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public final RequestManager m32337a(@NonNull Context context, @NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z) {
        RequestManagerFragment a = m32339a(fragmentManager, fragment);
        RequestManager d = a.m32343d();
        if (d == null) {
            d = this.f12138f.mo32325a(Glide.m33215a(context), a.m32347b(), a.m32342e(), context);
            if (z) {
                d.mo32161a();
            }
            a.m32349a(d);
        }
        return d;
    }

    @NonNull
    /* renamed from: a */
    public SupportRequestManagerFragment m32333a(androidx.fragment.app.FragmentManager fragmentManager) {
        return m32332a(fragmentManager, (Fragment) null);
    }

    @NonNull
    /* renamed from: a */
    public final SupportRequestManagerFragment m32332a(@NonNull androidx.fragment.app.FragmentManager fragmentManager, @Nullable Fragment fragment) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) fragmentManager.m38532c("com.bumptech.glide.manager");
        if (supportRequestManagerFragment != null) {
            return supportRequestManagerFragment;
        }
        SupportRequestManagerFragment supportRequestManagerFragment2 = this.f12136d.get(fragmentManager);
        if (supportRequestManagerFragment2 != null) {
            return supportRequestManagerFragment2;
        }
        SupportRequestManagerFragment supportRequestManagerFragment3 = new SupportRequestManagerFragment();
        supportRequestManagerFragment3.m32305d(fragment);
        this.f12136d.put(fragmentManager, supportRequestManagerFragment3);
        fragmentManager.m38549b().m38378a(supportRequestManagerFragment3, "com.bumptech.glide.manager").mo38374b();
        this.f12137e.obtainMessage(2, fragmentManager).sendToTarget();
        return supportRequestManagerFragment3;
    }

    @NonNull
    /* renamed from: a */
    public final RequestManager m32336a(@NonNull Context context, @NonNull androidx.fragment.app.FragmentManager fragmentManager, @Nullable Fragment fragment, boolean z) {
        SupportRequestManagerFragment a = m32332a(fragmentManager, fragment);
        RequestManager La = a.m32314La();
        if (La == null) {
            La = this.f12138f.mo32325a(Glide.m33215a(context), a.m32316Ja(), a.m32313Ma(), context);
            if (z) {
                La.mo32161a();
            }
            a.m32310a(La);
        }
        return La;
    }
}
