package com.p262mh.webappStart.android_plugin_impl.adapter;

import android.content.Context;
import android.support.p019v4.view.PagerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.gen.p172mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.view.View$OnTouchListenerC8273a;
import it.sephiroth.android.library.imagezoom.ImageViewTouch;
import it.sephiroth.android.library.imagezoom.ImageViewTouchBase;
import java.io.File;
import java.util.List;

/* renamed from: com.mh.webappStart.android_plugin_impl.adapter.ImagePager */
/* loaded from: classes4.dex */
public class ImagePager extends PagerAdapter {

    /* renamed from: a */
    private Context f26419a;

    /* renamed from: b */
    private List<String> f26420b;

    /* renamed from: c */
    private IWebFragmentController f26421c;

    /* renamed from: d */
    private View$OnTouchListenerC8273a.AbstractC8275a f26422d;

    /* renamed from: e */
    private ImageViewTouch f26423e;

    @Override // android.support.p019v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public ImagePager(Context context, List<String> list, IWebFragmentController iWebFragmentController) {
        this.f26419a = context;
        this.f26420b = list;
        this.f26421c = iWebFragmentController;
    }

    /* renamed from: a */
    public void m43416a(View$OnTouchListenerC8273a.AbstractC8275a aVar) {
        this.f26422d = aVar;
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        return this.f26420b.size();
    }

    /* renamed from: a */
    public View instantiateItem(ViewGroup viewGroup, int i) {
        String str;
        Log.e("ImagePager", "instantiateItem: position " + i);
        ImageViewTouch imageViewTouch = new ImageViewTouch(this.f26421c.getContext());
        imageViewTouch.setDisplayType(ImageViewTouchBase.DisplayType.FIT_TO_SCREEN);
        imageViewTouch.setDoubleTapEnabled(false);
        imageViewTouch.setOnTouchListener(new View$OnTouchListenerC8273a(this.f26421c.getContext(), new View$OnTouchListenerC8273a.AbstractC8275a() { // from class: com.mh.webappStart.android_plugin_impl.adapter.ImagePager.1
            @Override // com.p262mh.webappStart.view.View$OnTouchListenerC8273a.AbstractC8275a
            /* renamed from: a */
            public void mo43264a() {
                Log.e("ImagePager", "oneClick: ");
                if (ImagePager.this.f26422d != null) {
                    ImagePager.this.f26422d.mo43264a();
                }
            }

            @Override // com.p262mh.webappStart.view.View$OnTouchListenerC8273a.AbstractC8275a
            /* renamed from: b */
            public void mo43263b() {
                Log.e("ImagePager", "doubleClick: ");
                if (ImagePager.this.f26422d != null) {
                    ImagePager.this.f26422d.mo43263b();
                }
            }
        }));
        viewGroup.addView(imageViewTouch);
        if (this.f26420b.get(i).startsWith("app:///")) {
            str = this.f26421c.realPath(this.f26420b.get(i));
            SelectionSpec.getInstance().imageEngine.load(this.f26419a, imageViewTouch, new File(str));
        } else {
            str = this.f26420b.get(i);
            SelectionSpec.getInstance().imageEngine.load(this.f26419a, imageViewTouch, str);
        }
        Log.e("ImagePager", "realPath: " + str);
        return imageViewTouch;
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        this.f26423e = (ImageViewTouch) obj;
    }

    /* renamed from: a */
    public ImageViewTouch m43419a() {
        return this.f26423e;
    }
}
