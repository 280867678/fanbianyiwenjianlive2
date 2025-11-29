package com.niming.weipa.ui.profile;

import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.k0;
import com.lzy.okgo.model.Progress;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.e.c;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.ui.profile.adapter.i;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileLikePrivatePhotoFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J \u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0014¨\u0006\u000f"}, d2 = {"Lcom/niming/weipa/ui/profile/ProfileLikePrivatePhotoFragment;", "Lcom/niming/weipa/ui/profile/profile_home/BasePrivatePhotoFragment;", "()V", "getVideoInfo", "", "onPhotoDialogDisMiss", "onProfileAdapterChangeEvent", NotificationCompat.i0, "Lcom/niming/weipa/model/ProfileAdapterChangeEvent;", "onVideoItemClick", "position", "", Progress.TAG, "id", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class l extends com.niming.weipa.ui.profile.profile_home.a {
    public static final a H0 = new a(null);
    private HashMap G0;

    /* compiled from: ProfileLikePrivatePhotoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final l a() {
            Bundle bundle = new Bundle();
            l lVar = new l();
            lVar.setArguments(bundle);
            return lVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: ProfileLikePrivatePhotoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = g.a(result.getDataStr("data"), PhotosListModel.class);
                if (a2 == null) {
                    return;
                }
                if (((com.niming.weipa.base.a) l.this).w0 == 1) {
                    i u = l.this.u();
                    if (u != null) {
                        u.replaceAll(a2);
                    }
                } else {
                    i u2 = l.this.u();
                    if (u2 != null) {
                        u2.addAll(a2);
                    }
                    if (k0.a((Collection) a2)) {
                        l lVar = l.this;
                        ((com.niming.weipa.base.a) lVar).w0--;
                    }
                }
            }
            l.this.setStatusComplete();
            if (l.this.w() != null) {
                XRefreshLayout w = l.this.w();
                if (w != null) {
                    w.g();
                }
                XRefreshLayout w2 = l.this.w();
                if (w2 != null) {
                    w2.b();
                }
            }
        }
    }

    @Override // com.niming.weipa.ui.profile.profile_home.a
    public View a(int i) {
        if (this.G0 == null) {
            this.G0 = new HashMap();
        }
        View view = (View) this.G0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.G0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.ui.profile.profile_home.a, com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    @Override // com.niming.weipa.ui.profile.profile_home.a
    public void t() {
        HashMap hashMap = this.G0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.ui.profile.profile_home.a
    protected void y() {
        c.b().u(this.w0, new b());
    }

    @Override // com.niming.weipa.ui.profile.profile_home.a
    public void z() {
        y();
    }

    @Override // com.niming.weipa.ui.profile.profile_home.a
    protected void a(int i, int i2, int i3) {
        i u = u();
        if (u != null) {
            PhotosListModel photosListModel = u.getData().get(i);
            Intrinsics.checkExpressionValueIsNotNull(photosListModel, "photosListModel");
            b(photosListModel.getId());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.adapter.PrivatePhotoAdapter");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull ProfileAdapterChangeEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.getIndex() == 2) {
            Boolean like = event.getLike();
            Intrinsics.checkExpressionValueIsNotNull(like, "event.getLike()");
            if (like.booleanValue()) {
                y();
            }
        }
    }
}
