package com.seven.movie.player.mvp.p099ui.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.C4054R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonservice.p069ad.bean.PPreview;
import com.seven.movie.player.C5252R;
import com.seven.movie.player.mvp.p099ui.adapter.PreviewHotspotAdapter;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.seven.movie.player.mvp.ui.widget.dialog.PreviewDialog */
/* loaded from: classes2.dex */
public class PreviewDialog extends Dialog {
    private ImageView ivLast;
    private ImageView ivNext;
    PreviewHotspotAdapter mAdapter;
    private PPreview mPreviewJpg;
    PreviewClick previewClick;
    private TextView tvHotspot;
    private TextView tvHotspotInto;
    private ViewPager vpViewPager;
    private List<String> mList = new ArrayList();
    private int position = 0;
    boolean isCanPlay = true;

    /* renamed from: com.seven.movie.player.mvp.ui.widget.dialog.PreviewDialog$PreviewClick */
    /* loaded from: classes2.dex */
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
        super(context, C4054R.C4062style.Dialog_base);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5252R.C5259layout.dialog_hotspot);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        getWindow().setLayout(-1, -2);
        getWindow().setAttributes(attributes);
        getWindow().setGravity(17);
        setCanceledOnTouchOutside(true);
        getWindow().setWindowAnimations(C4054R.C4062style.dialogWindowAnim);
        initView();
    }

    private void initView() {
        this.vpViewPager = (ViewPager) findViewById(C5252R.C5257id.vp_view_pager);
        this.ivLast = (ImageView) findViewById(C5252R.C5257id.iv_last);
        this.ivNext = (ImageView) findViewById(C5252R.C5257id.iv_next);
        this.tvHotspot = (TextView) findViewById(C5252R.C5257id.tv_hotspot);
        this.tvHotspotInto = (TextView) findViewById(C5252R.C5257id.tv_hotspot_into);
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
        setText((this.position + 1) + "/" + this.mList.size());
        this.vpViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.PreviewDialog.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i2, float f, int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i2) {
                PreviewDialog.this.setText((i2 + 1) + "/" + PreviewDialog.this.mList.size());
                int i3 = 8;
                PreviewDialog.this.ivLast.setVisibility(i2 == 0 ? 8 : 0);
                ImageView imageView2 = PreviewDialog.this.ivNext;
                if (i2 != PreviewDialog.this.mList.size() - 1) {
                    i3 = 0;
                }
                imageView2.setVisibility(i3);
                PreviewDialog.this.position = i2;
                PreviewDialog.this.setTimeData();
            }
        });
        this.ivLast.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.PreviewDialog.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                PreviewDialog.this.vpViewPager.setCurrentItem(PreviewDialog.access$306(PreviewDialog.this));
            }
        });
        this.ivNext.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.PreviewDialog.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                PreviewDialog.this.vpViewPager.setCurrentItem(PreviewDialog.access$304(PreviewDialog.this));
            }
        });
        this.tvHotspotInto.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.PreviewDialog.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                PreviewDialog.this.dismiss();
                int intValue = PreviewDialog.this.mPreviewJpg.getSecond().get(PreviewDialog.this.position).intValue();
                PreviewClick previewClick = PreviewDialog.this.previewClick;
                if (previewClick != null) {
                    previewClick.onPreviewClick(intValue);
                }
            }
        });
        setTimeData();
    }

    public void setTimeData() {
        int i = 0;
        this.tvHotspotInto.setText(String.format("跳转到%s", CommonUtil.stringForTime(this.mPreviewJpg.getSecond().get(this.position).intValue() * 1000)));
        TextView textView = this.tvHotspotInto;
        if (!this.isCanPlay) {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public void setText(String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), C5252R.C5255color.text_9f)), str.indexOf("/"), str.length(), 34);
        this.tvHotspot.setText(spannableString);
    }

    public void setData(PPreview pPreview) {
        this.mPreviewJpg = pPreview;
        ArrayList arrayList = new ArrayList();
        if (pPreview != null) {
            for (int i = 0; i < pPreview.getSecond().size(); i++) {
                arrayList.add(HImageConfig.getImgUrlOutside(String.format(pPreview.getUrl(), pPreview.getSecond().get(i))));
            }
            this.mList = arrayList;
            PreviewHotspotAdapter previewHotspotAdapter = this.mAdapter;
            if (previewHotspotAdapter != null) {
                previewHotspotAdapter.refreshData(arrayList);
            }
        }
    }

    public void show(int i, boolean z) {
        this.position = i;
        this.isCanPlay = z;
        ViewPager viewPager = this.vpViewPager;
        if (viewPager != null) {
            viewPager.setCurrentItem(i);
            int i2 = 8;
            this.ivLast.setVisibility(i == 0 ? 8 : 0);
            ImageView imageView = this.ivNext;
            if (i != this.mList.size() - 1) {
                i2 = 0;
            }
            imageView.setVisibility(i2);
            setTimeData();
        }
        show();
    }
}
