package com.google.android.material.transition.platform;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.transition.Transition;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import com.google.android.material.C3162R;
import com.google.android.material.internal.ContextUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.lody.virtual.remote.InstalledAppInfo;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class MaterialContainerTransformSharedElementCallback extends SharedElementCallback {
    @Nullable

    /* renamed from: a */
    public static WeakReference<View> f24294a;
    @Nullable

    /* renamed from: e */
    public Rect f24298e;

    /* renamed from: b */
    public boolean f24295b = true;

    /* renamed from: c */
    public boolean f24296c = true;

    /* renamed from: d */
    public boolean f24297d = false;
    @Nullable

    /* renamed from: f */
    public ShapeProvider f24299f = new ShapeableViewShapeProvider();

    /* loaded from: classes.dex */
    public interface ShapeProvider {
        @Nullable
        /* renamed from: a */
        ShapeAppearanceModel mo19197a(@NonNull View view);
    }

    /* loaded from: classes.dex */
    public static class ShapeableViewShapeProvider implements ShapeProvider {
        @Override // com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.ShapeProvider
        @Nullable
        /* renamed from: a */
        public ShapeAppearanceModel mo19197a(@NonNull View view) {
            if (view instanceof Shapeable) {
                return ((Shapeable) view).getShapeAppearanceModel();
            }
            return null;
        }
    }

    /* renamed from: c */
    public static void m19200c(Window window) {
        window.getDecorView().getBackground().mutate().setColorFilter(BlendModeColorFilterCompat.m40056a(0, BlendModeCompat.CLEAR));
    }

    /* renamed from: d */
    public static void m19199d(Window window) {
        window.getDecorView().getBackground().mutate().clearColorFilter();
    }

    /* renamed from: e */
    public final void m19198e(final Window window) {
        Transition sharedElementEnterTransition = window.getSharedElementEnterTransition();
        if (sharedElementEnterTransition instanceof MaterialContainerTransform) {
            MaterialContainerTransform materialContainerTransform = (MaterialContainerTransform) sharedElementEnterTransition;
            if (!this.f24297d) {
                window.setSharedElementReenterTransition(null);
            }
            if (this.f24296c) {
                m19203a(window, materialContainerTransform);
                materialContainerTransform.addListener(new TransitionListenerAdapter() { // from class: com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.1
                    @Override // com.google.android.material.transition.platform.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                    public void onTransitionEnd(Transition transition) {
                        MaterialContainerTransformSharedElementCallback.m19199d(window);
                    }

                    @Override // com.google.android.material.transition.platform.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                    public void onTransitionStart(Transition transition) {
                        MaterialContainerTransformSharedElementCallback.m19200c(window);
                    }
                });
            }
        }
    }

    @Override // android.app.SharedElementCallback
    @Nullable
    public Parcelable onCaptureSharedElementSnapshot(@NonNull View view, @NonNull Matrix matrix, @NonNull RectF rectF) {
        f24294a = new WeakReference<>(view);
        return super.onCaptureSharedElementSnapshot(view, matrix, rectF);
    }

    @Override // android.app.SharedElementCallback
    @Nullable
    public View onCreateSnapshotView(@NonNull Context context, @Nullable Parcelable parcelable) {
        WeakReference<View> weakReference;
        View view;
        ShapeAppearanceModel a;
        View onCreateSnapshotView = super.onCreateSnapshotView(context, parcelable);
        if (!(onCreateSnapshotView == null || (weakReference = f24294a) == null || this.f24299f == null || (view = weakReference.get()) == null || (a = this.f24299f.mo19197a(view)) == null)) {
            onCreateSnapshotView.setTag(C3162R.C3166id.mtrl_motion_snapshot_view, a);
        }
        return onCreateSnapshotView;
    }

    @Override // android.app.SharedElementCallback
    public void onMapSharedElements(@NonNull List<String> list, @NonNull Map<String, View> map) {
        View view;
        Activity a;
        if (!list.isEmpty() && !map.isEmpty() && (view = map.get(list.get(0))) != null && (a = ContextUtils.m20591a(view.getContext())) != null) {
            Window window = a.getWindow();
            if (this.f24295b) {
                m19198e(window);
            } else {
                m19205a(a, window);
            }
        }
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementEnd(@NonNull List<String> list, @NonNull List<View> list2, @NonNull List<View> list3) {
        if (!list2.isEmpty() && (list2.get(0).getTag(C3162R.C3166id.mtrl_motion_snapshot_view) instanceof View)) {
            list2.get(0).setTag(C3162R.C3166id.mtrl_motion_snapshot_view, null);
        }
        if (!this.f24295b && !list2.isEmpty()) {
            this.f24298e = TransitionUtils.m19152c(list2.get(0));
        }
        this.f24295b = false;
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementStart(@NonNull List<String> list, @NonNull List<View> list2, @NonNull List<View> list3) {
        if (!list2.isEmpty() && !list3.isEmpty()) {
            list2.get(0).setTag(C3162R.C3166id.mtrl_motion_snapshot_view, list3.get(0));
        }
        if (!this.f24295b && !list2.isEmpty() && this.f24298e != null) {
            View view = list2.get(0);
            view.measure(View.MeasureSpec.makeMeasureSpec(this.f24298e.width(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec(this.f24298e.height(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
            Rect rect = this.f24298e;
            view.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    /* renamed from: a */
    public final void m19205a(final Activity activity, final Window window) {
        Transition sharedElementReturnTransition = window.getSharedElementReturnTransition();
        if (sharedElementReturnTransition instanceof MaterialContainerTransform) {
            MaterialContainerTransform materialContainerTransform = (MaterialContainerTransform) sharedElementReturnTransition;
            materialContainerTransform.m19231b(true);
            materialContainerTransform.addListener(new TransitionListenerAdapter() { // from class: com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.2
                @Override // com.google.android.material.transition.platform.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                public void onTransitionEnd(Transition transition) {
                    View view;
                    if (!(MaterialContainerTransformSharedElementCallback.f24294a == null || (view = (View) MaterialContainerTransformSharedElementCallback.f24294a.get()) == null)) {
                        view.setAlpha(1.0f);
                        WeakReference unused = MaterialContainerTransformSharedElementCallback.f24294a = null;
                    }
                    activity.finish();
                    activity.overridePendingTransition(0, 0);
                }
            });
            if (this.f24296c) {
                m19203a(window, materialContainerTransform);
                materialContainerTransform.addListener(new TransitionListenerAdapter() { // from class: com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.3
                    @Override // com.google.android.material.transition.platform.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                    public void onTransitionStart(Transition transition) {
                        MaterialContainerTransformSharedElementCallback.m19200c(window);
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public static void m19203a(Window window, MaterialContainerTransform materialContainerTransform) {
        if (materialContainerTransform.getDuration() >= 0) {
            window.setTransitionBackgroundFadeDuration(materialContainerTransform.getDuration());
        }
    }
}
