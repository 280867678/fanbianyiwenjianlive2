package com.previewlibrary.view;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0235i;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.view.ViewCompat;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.previewlibrary.C11281R;
import com.previewlibrary.C11290b;
import com.previewlibrary.GPVideoPlayerActivity;
import com.previewlibrary.GPreviewActivity;
import com.previewlibrary.enitity.IThumbViewInfo;
import com.previewlibrary.p313a.AbstractC11288b;
import com.previewlibrary.p313a.AbstractC11289c;
import com.previewlibrary.wight.SmoothImageView;
import uk.p611co.senab2.photoview2.View$OnTouchListenerC22295d;

/* loaded from: classes4.dex */
public class BasePhotoFragment extends Fragment {

    /* renamed from: f */
    public static AbstractC11289c f38612f = null;

    /* renamed from: g */
    static final /* synthetic */ boolean f38613g = !BasePhotoFragment.class.desiredAssertionStatus();

    /* renamed from: h */
    private static final String f38614h = "is_trans_photo";

    /* renamed from: i */
    private static final String f38615i = "isSingleFling";

    /* renamed from: j */
    private static final String f38616j = "key_item";

    /* renamed from: k */
    private static final String f38617k = "isDrag";

    /* renamed from: l */
    private static final String f38618l = "sensitivity";

    /* renamed from: a */
    protected SmoothImageView f38619a;

    /* renamed from: b */
    protected View f38620b;

    /* renamed from: c */
    protected View f38621c;

    /* renamed from: d */
    protected AbstractC11288b f38622d;

    /* renamed from: e */
    protected View f38623e;

    /* renamed from: m */
    private IThumbViewInfo f38624m;

    /* renamed from: n */
    private boolean f38625n = false;

    /* renamed from: a */
    public static BasePhotoFragment m33992a(Class<? extends BasePhotoFragment> cls, IThumbViewInfo iThumbViewInfo, boolean z, boolean z2, boolean z3, float f) {
        BasePhotoFragment basePhotoFragment;
        try {
            basePhotoFragment = cls.newInstance();
        } catch (Exception unused) {
            basePhotoFragment = new BasePhotoFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(f38616j, iThumbViewInfo);
        bundle.putBoolean(f38614h, z);
        bundle.putBoolean(f38615i, z2);
        bundle.putBoolean(f38617k, z3);
        bundle.putFloat(f38618l, f);
        basePhotoFragment.setArguments(bundle);
        return basePhotoFragment;
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        return layoutInflater.inflate(C11281R.C11285layout.fragment_image_photo_layout, viewGroup, false);
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0235i
    public void onViewCreated(View view, @AbstractC0209ag Bundle bundle) {
        super.onViewCreated(view, bundle);
        m33995a(view);
        m33989d();
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0235i
    public void onStop() {
        C11290b.m34009a().m34007b().onStop(this);
        super.onStop();
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0235i
    public void onDestroyView() {
        super.onDestroyView();
        m33998a();
    }

    @Override // android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C11290b.m34009a().m34007b().clearMemory(getActivity());
        if (getActivity() != null && getActivity().isFinishing()) {
            f38612f = null;
        }
    }

    /* renamed from: a */
    public void m33998a() {
        this.f38625n = false;
    }

    /* renamed from: a */
    private void m33995a(View view) {
        this.f38621c = view.findViewById(C11281R.C11284id.loading);
        this.f38619a = (SmoothImageView) view.findViewById(C11281R.C11284id.photoView);
        this.f38623e = view.findViewById(C11281R.C11284id.btnVideo);
        this.f38620b = view.findViewById(C11281R.C11284id.rootView);
        this.f38620b.setDrawingCacheEnabled(false);
        this.f38619a.setDrawingCacheEnabled(false);
        this.f38623e.setOnClickListener(new View.OnClickListener() { // from class: com.previewlibrary.view.BasePhotoFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String c = BasePhotoFragment.this.f38624m.mo34002c();
                if (c != null && !c.isEmpty()) {
                    if (BasePhotoFragment.f38612f != null) {
                        BasePhotoFragment.f38612f.m34010a(c);
                    } else {
                        GPVideoPlayerActivity.m34046a(BasePhotoFragment.this.getContext(), c);
                    }
                }
            }
        });
        this.f38619a.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.previewlibrary.view.BasePhotoFragment.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view2) {
                Log.i("test", "onLongClick");
                return false;
            }
        });
        this.f38622d = new AbstractC11288b() { // from class: com.previewlibrary.view.BasePhotoFragment.3
            @Override // com.previewlibrary.p313a.AbstractC11288b
            /* renamed from: a */
            public void mo33988a() {
                BasePhotoFragment.this.f38621c.setVisibility(8);
                String c = BasePhotoFragment.this.f38624m.mo34002c();
                if (c == null || c.isEmpty()) {
                    BasePhotoFragment.this.f38623e.setVisibility(8);
                    return;
                }
                BasePhotoFragment.this.f38623e.setVisibility(0);
                ViewCompat.animate(BasePhotoFragment.this.f38623e).alpha(1.0f).setDuration(1000L).start();
            }

            @Override // com.previewlibrary.p313a.AbstractC11288b
            /* renamed from: a */
            public void mo33987a(Drawable drawable) {
                BasePhotoFragment.this.f38621c.setVisibility(8);
                BasePhotoFragment.this.f38623e.setVisibility(8);
                if (drawable != null) {
                    BasePhotoFragment.this.f38619a.setImageDrawable(drawable);
                }
            }
        };
    }

    /* renamed from: d */
    private void m33989d() {
        boolean z;
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean(f38615i);
            this.f38624m = (IThumbViewInfo) arguments.getParcelable(f38616j);
            if (f38613g || this.f38624m != null) {
                this.f38619a.setDrag(arguments.getBoolean(f38617k), arguments.getFloat(f38618l));
                this.f38619a.setThumbRect(this.f38624m.mo34004b());
                this.f38620b.setTag(this.f38624m.mo34006a());
                this.f38625n = arguments.getBoolean(f38614h, false);
                if (this.f38624m.mo34006a().toLowerCase().contains(".gif")) {
                    this.f38619a.setZoomable(false);
                    C11290b.m34009a().m34007b().displayGifImage(this, this.f38624m.mo34006a(), this.f38619a, this.f38622d);
                } else {
                    C11290b.m34009a().m34007b().displayImage(getActivity(), this.f38624m, this.f38619a, this.f38622d);
                }
            } else {
                throw new AssertionError();
            }
        } else {
            z = true;
        }
        if (!this.f38625n) {
            this.f38620b.setBackgroundColor(-16777216);
        } else {
            this.f38619a.setMinimumScale(0.7f);
        }
        if (z) {
            this.f38619a.setOnViewTapListener(new View$OnTouchListenerC22295d.AbstractC22304g() { // from class: com.previewlibrary.view.BasePhotoFragment.4
                @Override // uk.p611co.senab2.photoview2.View$OnTouchListenerC22295d.AbstractC22304g
                /* renamed from: a */
                public void mo0a(View view, float f, float f2) {
                }
            });
            this.f38619a.setOnViewTapListener(new View$OnTouchListenerC22295d.AbstractC22304g() { // from class: com.previewlibrary.view.BasePhotoFragment.5
                @Override // uk.p611co.senab2.photoview2.View$OnTouchListenerC22295d.AbstractC22304g
                /* renamed from: a */
                public void mo0a(View view, float f, float f2) {
                    if (BasePhotoFragment.this.f38619a.m33974a()) {
                        ((GPreviewActivity) BasePhotoFragment.this.getActivity()).m34045a();
                    }
                }
            });
        } else {
            this.f38619a.setOnPhotoTapListener(new View$OnTouchListenerC22295d.AbstractC22301d() { // from class: com.previewlibrary.view.BasePhotoFragment.6
                @Override // uk.p611co.senab2.photoview2.View$OnTouchListenerC22295d.AbstractC22301d
                /* renamed from: a */
                public void mo4a() {
                }

                @Override // uk.p611co.senab2.photoview2.View$OnTouchListenerC22295d.AbstractC22301d
                /* renamed from: a */
                public void mo3a(View view, float f, float f2) {
                    if (BasePhotoFragment.this.f38619a.m33974a()) {
                        ((GPreviewActivity) BasePhotoFragment.this.getActivity()).m34045a();
                    }
                }
            });
        }
        this.f38619a.setAlphaChangeListener(new SmoothImageView.AbstractC11310a() { // from class: com.previewlibrary.view.BasePhotoFragment.7
            @Override // com.previewlibrary.wight.SmoothImageView.AbstractC11310a
            /* renamed from: a */
            public void mo33957a(int i) {
                if (i == 255) {
                    String c = BasePhotoFragment.this.f38624m.mo34002c();
                    if (c == null || c.isEmpty()) {
                        BasePhotoFragment.this.f38623e.setVisibility(8);
                    } else {
                        BasePhotoFragment.this.f38623e.setVisibility(0);
                    }
                } else {
                    BasePhotoFragment.this.f38623e.setVisibility(8);
                }
                BasePhotoFragment.this.f38620b.setBackgroundColor(BasePhotoFragment.m33997a(i / 255.0f, -16777216));
            }
        });
        this.f38619a.setTransformOutListener(new SmoothImageView.AbstractC11311b() { // from class: com.previewlibrary.view.BasePhotoFragment.8
            @Override // com.previewlibrary.wight.SmoothImageView.AbstractC11311b
            /* renamed from: a */
            public void mo33956a() {
                ((GPreviewActivity) BasePhotoFragment.this.getActivity()).m34045a();
            }
        });
    }

    /* renamed from: a */
    public static int m33997a(float f, int i) {
        return (Math.min(255, Math.max(0, (int) (f * 255.0f))) << 24) + (i & 16777215);
    }

    /* renamed from: b */
    public void m33991b() {
        this.f38619a.m33972a(new SmoothImageView.AbstractC11313d() { // from class: com.previewlibrary.view.BasePhotoFragment.9
            @Override // com.previewlibrary.wight.SmoothImageView.AbstractC11313d
            /* renamed from: a */
            public void mo33954a(SmoothImageView.Status status) {
                BasePhotoFragment.this.f38620b.setBackgroundColor(-16777216);
            }
        });
    }

    /* renamed from: a */
    public void m33993a(SmoothImageView.AbstractC11313d dVar) {
        this.f38619a.m33968b(dVar);
    }

    /* renamed from: a */
    public void m33996a(int i) {
        ViewCompat.animate(this.f38623e).alpha(0.0f).setDuration(SmoothImageView.getDuration()).start();
        this.f38620b.setBackgroundColor(i);
    }

    /* renamed from: c */
    public IThumbViewInfo m33990c() {
        return this.f38624m;
    }
}
