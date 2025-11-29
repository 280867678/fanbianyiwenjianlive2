package com.wasai.apk.fragment;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.p025v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p245b.GlideException;
import com.bumptech.glide.load.p252d.p255c.DrawableTransitionOptions;
import com.bumptech.glide.p237e.RequestListener;
import com.bumptech.glide.p237e.p238a.Target;
import com.github.chrisbanes.photoview.OnPhotoTapListener;
import com.github.chrisbanes.photoview.PhotoView;
import com.github.chrisbanes.photoview.PhotoViewAttacher;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.ActiveFileBean;
import com.wasai.apk.dialog.LookResourceDialog;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.view.LoadingView;

/* loaded from: classes2.dex */
public class PhotoFragment extends Fragment {

    /* renamed from: a */
    private PhotoView f22705a;

    /* renamed from: b */
    private FrameLayout f22706b;

    /* renamed from: c */
    private ImageView f22707c;

    /* renamed from: d */
    private View f22708d;

    /* renamed from: e */
    private LoadingView f22709e;

    /* renamed from: f */
    private BaseActivity f22710f;

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f22710f = (BaseActivity) getActivity();
        return layoutInflater.inflate(R.layout.fragment_photo_layout, viewGroup, false);
    }

    @Override // android.support.p025v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f22705a = (PhotoView) view.findViewById(R.id.content_pv);
        this.f22706b = (FrameLayout) view.findViewById(R.id.lock_fl);
        this.f22707c = (ImageView) view.findViewById(R.id.cover_iv);
        this.f22708d = view.findViewById(R.id.cover_v);
        this.f22709e = (LoadingView) view.findViewById(R.id.loading_lv);
        m4116a();
    }

    /* renamed from: a */
    protected void m4116a() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            final ActiveFileBean activeFileBean = (ActiveFileBean) arguments.getSerializable("active_file_bean");
            final int i = arguments.getInt("actor_id");
            if (activeFileBean != null) {
                if (activeFileBean.judgePrivate(i)) {
                    this.f22706b.setVisibility(0);
                    this.f22707c.setVisibility(0);
                    this.f22708d.setVisibility(0);
                    ImageLoadHelper.m4388d(this.f22710f, activeFileBean.t_file_url, this.f22707c);
                    this.f22706b.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.PhotoFragment.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            LookResourceDialog.m4221a(PhotoFragment.this.f22710f, activeFileBean, i, (OnCommonListener<Boolean>) null);
                        }
                    });
                } else {
                    this.f22708d.setVisibility(8);
                    this.f22707c.setVisibility(8);
                    this.f22706b.setVisibility(8);
                }
                final PhotoViewAttacher kVar = new PhotoViewAttacher(this.f22705a);
                Glide.m11476a(this).m11132a(activeFileBean.t_file_url).m11158a((TransitionOptions<?, ? super Drawable>) DrawableTransitionOptions.m10574a(300)).m11159a(new RequestListener<Drawable>() { // from class: com.wasai.apk.fragment.PhotoFragment.2
                    @Override // com.bumptech.glide.p237e.RequestListener
                    public boolean onLoadFailed(GlideException qVar, Object obj, Target<Drawable> hVar, boolean z) {
                        return false;
                    }

                    /* renamed from: a */
                    public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> hVar, DataSource aVar, boolean z) {
                        kVar.m9864g();
                        PhotoFragment.this.f22709e.setVisibility(8);
                        return false;
                    }
                }).m11167a((ImageView) this.f22705a);
                kVar.m9892a(new OnPhotoTapListener() { // from class: com.wasai.apk.fragment.PhotoFragment.3
                    @Override // com.github.chrisbanes.photoview.OnPhotoTapListener
                    /* renamed from: a */
                    public void mo4112a(ImageView imageView, float f, float f2) {
                        if (PhotoFragment.this.getActivity() != null) {
                            PhotoFragment.this.getActivity().finish();
                        } else if (PhotoFragment.this.f22710f != null) {
                            PhotoFragment.this.f22710f.finish();
                        }
                    }
                });
            }
        }
    }
}
