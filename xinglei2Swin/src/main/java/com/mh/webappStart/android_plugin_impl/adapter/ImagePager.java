package com.mh.webappStart.android_plugin_impl.adapter;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.view.MyClickListener;
import com.mh.webappStart.view.MyClickListener.MyClickCallBack;
import it.sephiroth.android.library.imagezoom.ImageViewTouch;
import it.sephiroth.android.library.imagezoom.ImageViewTouchBase.DisplayType;
import java.io.File;
import java.util.List;

public class ImagePager extends PagerAdapter {
    private Context context;
    private ImageViewTouch mCurrentView;
    private MyClickCallBack myClickListener;
    private List<String> strDrawables;
    private IWebFragmentController webViewFragment;

    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public ImagePager(Context context, List<String> list, IWebFragmentController iWebFragmentController) {
        this.context = context;
        this.strDrawables = list;
        this.webViewFragment = iWebFragmentController;
    }

    public void setMyClickListener(MyClickCallBack myClickCallBack) {
        this.myClickListener = myClickCallBack;
    }

    public int getCount() {
        return this.strDrawables.size();
    }

    public View instantiateItem(ViewGroup viewGroup, int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("instantiateItem: position ");
        stringBuilder.append(i);
        String str = "ImagePager";
        Log.e(str, stringBuilder.toString());
        View imageViewTouch = new ImageViewTouch(this.webViewFragment.getContext());
        imageViewTouch.setDisplayType(DisplayType.FIT_TO_SCREEN);
        imageViewTouch.setDoubleTapEnabled(false);
        imageViewTouch.setOnTouchListener(new MyClickListener(this.webViewFragment.getContext(), new MyClickCallBack() {
            public void oneClick() {
                Log.e("ImagePager", "oneClick: ");
                if (ImagePager.this.myClickListener != null) {
                    ImagePager.this.myClickListener.oneClick();
                }
            }

            public void doubleClick() {
                Log.e("ImagePager", "doubleClick: ");
                if (ImagePager.this.myClickListener != null) {
                    ImagePager.this.myClickListener.doubleClick();
                }
            }
        }));
        viewGroup.addView(imageViewTouch);
        if (((String) this.strDrawables.get(i)).startsWith("app:///") != null) {
            viewGroup = this.webViewFragment.realPath((String) this.strDrawables.get(i));
            SelectionSpec.getInstance().imageEngine.load(this.context, imageViewTouch, new File(viewGroup));
        } else {
            viewGroup = (String) this.strDrawables.get(i);
            SelectionSpec.getInstance().imageEngine.load(this.context, imageViewTouch, viewGroup);
        }
        i = new StringBuilder();
        i.append("realPath: ");
        i.append(viewGroup);
        Log.e(str, i.toString());
        return imageViewTouch;
    }

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        this.mCurrentView = (ImageViewTouch) obj;
    }

    public ImageViewTouch getPrimaryItem() {
        return this.mCurrentView;
    }
}
