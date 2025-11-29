package com.seven.movie.player.mvp.ui.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonservice.ad.bean.PPreview;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.adapter.PreviewHotspotAdapter;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import java.util.ArrayList;
import java.util.List;

public class PreviewDialog extends Dialog {
    boolean isCanPlay = true;
    private ImageView ivLast;
    private ImageView ivNext;
    PreviewHotspotAdapter mAdapter;
    private List<String> mList = new ArrayList();
    private PPreview mPreviewJpg;
    private int position = null;
    PreviewClick previewClick;
    private TextView tvHotspot;
    private TextView tvHotspotInto;
    private ViewPager vpViewPager;

    public interface PreviewClick {
        void onPreviewClick(int i);
    }

    static /* synthetic */ int access$304(PreviewDialog previewDialog) {
        int i = previewDialog.position + 1;
        previewDialog.position = i;
        return i;
    }

    static /* synthetic */ int access$306(PreviewDialog previewDialog) {
        int i = previewDialog.position - 1;
        previewDialog.position = i;
        return i;
    }

    public void setPreviewClick(PreviewClick previewClick) {
        this.previewClick = previewClick;
    }

    public PreviewDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_hotspot);
        bundle = getWindow().getAttributes();
        getWindow().setLayout(-1, -2);
        getWindow().setAttributes(bundle);
        getWindow().setGravity(17);
        setCanceledOnTouchOutside(true);
        getWindow().setWindowAnimations(R$style.dialogWindowAnim);
        initView();
    }

    private void initView() {
        this.vpViewPager = (ViewPager) findViewById(R.id.vp_view_pager);
        this.ivLast = (ImageView) findViewById(R.id.iv_last);
        this.ivNext = (ImageView) findViewById(R.id.iv_next);
        this.tvHotspot = (TextView) findViewById(R.id.tv_hotspot);
        this.tvHotspotInto = (TextView) findViewById(R.id.tv_hotspot_into);
        int i = 8;
        this.ivLast.setVisibility(this.position == 0 ? 8 : 0);
        ImageView imageView = this.ivNext;
        if (this.position != this.mList.size() - 1) {
            i = 0;
        }
        imageView.setVisibility(i);
        this.mAdapter = new PreviewHotspotAdapter(getContext(), this.mList);
        this.vpViewPager.setAdapter(this.mAdapter);
        this.vpViewPager.setCurrentItem(this.position);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.position + 1);
        stringBuilder.append("/");
        stringBuilder.append(this.mList.size());
        setText(stringBuilder.toString());
        this.vpViewPager.addOnPageChangeListener(new OnPageChangeListener() {
            public void onPageScrollStateChanged(int i) {
            }

            public void onPageScrolled(int i, float f, int i2) {
            }

            public void onPageSelected(int i) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(i + 1);
                stringBuilder.append("/");
                stringBuilder.append(PreviewDialog.this.mList.size());
                PreviewDialog.this.setText(stringBuilder.toString());
                int i2 = 8;
                PreviewDialog.this.ivLast.setVisibility(i == 0 ? 8 : 0);
                ImageView access$200 = PreviewDialog.this.ivNext;
                if (i != PreviewDialog.this.mList.size() - 1) {
                    i2 = 0;
                }
                access$200.setVisibility(i2);
                PreviewDialog.this.position = i;
                PreviewDialog.this.setTimeData();
            }
        });
        this.ivLast.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                PreviewDialog.this.vpViewPager.setCurrentItem(PreviewDialog.access$306(PreviewDialog.this));
            }
        });
        this.ivNext.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                PreviewDialog.this.vpViewPager.setCurrentItem(PreviewDialog.access$304(PreviewDialog.this));
            }
        });
        this.tvHotspotInto.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                PreviewDialog.this.dismiss();
                view = ((Integer) PreviewDialog.this.mPreviewJpg.getSecond().get(PreviewDialog.this.position)).intValue();
                PreviewClick previewClick = PreviewDialog.this.previewClick;
                if (previewClick != null) {
                    previewClick.onPreviewClick(view);
                }
            }
        });
        setTimeData();
    }

    public void setTimeData() {
        TextView textView = this.tvHotspotInto;
        Object[] objArr = new Object[1];
        int i = 0;
        objArr[0] = CommonUtil.stringForTime(((Integer) this.mPreviewJpg.getSecond().get(this.position)).intValue() * 1000);
        textView.setText(String.format("跳转到%s", objArr));
        textView = this.tvHotspotInto;
        if (!this.isCanPlay) {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public void setText(String str) {
        CharSequence spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.text_9f)), str.indexOf("/"), str.length(), 34);
        this.tvHotspot.setText(spannableString);
    }

    public void setData(PPreview pPreview) {
        this.mPreviewJpg = pPreview;
        List arrayList = new ArrayList();
        if (pPreview != null) {
            for (int i = 0; i < pPreview.getSecond().size(); i++) {
                arrayList.add(HImageConfig.getImgUrlOutside(String.format(pPreview.getUrl(), new Object[]{pPreview.getSecond().get(i)})));
            }
            this.mList = arrayList;
            pPreview = this.mAdapter;
            if (pPreview != null) {
                pPreview.refreshData(arrayList);
            }
        }
    }

    public void show(int i, boolean z) {
        this.position = i;
        this.isCanPlay = z;
        z = this.vpViewPager;
        if (z) {
            z.setCurrentItem(i);
            int i2 = 8;
            this.ivLast.setVisibility(i == 0 ? 8 : 0);
            z = this.ivNext;
            if (i != this.mList.size() - 1) {
                i2 = 0;
            }
            z.setVisibility(i2);
            setTimeData();
        }
        show();
    }
}
