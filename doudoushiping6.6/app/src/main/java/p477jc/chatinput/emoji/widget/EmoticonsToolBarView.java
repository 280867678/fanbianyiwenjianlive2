package p477jc.chatinput.emoji.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import co.tinode.tinodesdk.C1908R;
import java.io.IOException;
import java.util.ArrayList;
import p477jc.chatinput.emoji.ImageLoader;
import p477jc.chatinput.emoji.data.PageSetEntity;

/* renamed from: jc.chatinput.emoji.widget.EmoticonsToolBarView */
/* loaded from: classes.dex */
public class EmoticonsToolBarView extends RelativeLayout {
    protected HorizontalScrollView hsv_toolbar;
    protected LinearLayout ly_tool;
    protected int mBtnWidth;
    protected Context mContext;
    protected LayoutInflater mInflater;
    protected OnToolBarItemClickListener mItemClickListeners;
    protected ArrayList<View> mToolBtnList;

    /* renamed from: jc.chatinput.emoji.widget.EmoticonsToolBarView$OnToolBarItemClickListener */
    /* loaded from: classes.dex */
    public interface OnToolBarItemClickListener {
        void onToolBarItemClick(PageSetEntity pageSetEntity);
    }

    public EmoticonsToolBarView(Context context) {
        this(context, null);
    }

    public EmoticonsToolBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mToolBtnList = new ArrayList<>();
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.mInflater.inflate(C1908R.C1912layout.jccore_view_emoticonstoolbar, this);
        this.mContext = context;
        this.mBtnWidth = (int) context.getResources().getDimension(C1908R.dimen.jccore_bar_tool_btn_width);
        this.hsv_toolbar = (HorizontalScrollView) findViewById(C1908R.C1911id.hsv_toolbar);
        this.ly_tool = (LinearLayout) findViewById(C1908R.C1911id.ly_tool);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (getChildCount() > 3) {
            throw new IllegalArgumentException("can host only two direct child");
        }
    }

    public void addFixedToolItemView(View view, boolean z) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.hsv_toolbar.getLayoutParams();
        if (view.getId() <= 0) {
            view.setId(z ? C1908R.C1911id.jccore_id_toolbar_right : C1908R.C1911id.jccore_id_toolbar_left);
        }
        if (z) {
            layoutParams.addRule(11);
            layoutParams2.addRule(0, view.getId());
        } else {
            layoutParams.addRule(9);
            layoutParams2.addRule(1, view.getId());
        }
        addView(view, layoutParams);
        this.hsv_toolbar.setLayoutParams(layoutParams2);
    }

    protected View getCommonItemToolBtn() {
        LayoutInflater layoutInflater = this.mInflater;
        if (layoutInflater == null) {
            return null;
        }
        return layoutInflater.inflate(C1908R.C1912layout.jccore_item_toolbtn, (ViewGroup) null);
    }

    protected void initItemToolBtn(View view, int i, final PageSetEntity pageSetEntity, View.OnClickListener onClickListener) {
        ImageView imageView = (ImageView) view.findViewById(C1908R.C1911id.iv_icon);
        if (i > 0) {
            imageView.setImageResource(i);
        }
        imageView.setLayoutParams(new LinearLayout.LayoutParams(this.mBtnWidth, -1));
        if (pageSetEntity != null) {
            imageView.setTag(C1908R.C1911id.jccore_id_tag_pageset, pageSetEntity);
            try {
                ImageLoader.getInstance(this.mContext).displayImage(pageSetEntity.getIconUri(), imageView);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        if (onClickListener == null) {
            onClickListener = new View.OnClickListener() { // from class: jc.chatinput.emoji.widget.EmoticonsToolBarView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (EmoticonsToolBarView.this.mItemClickListeners != null && pageSetEntity != null) {
                        EmoticonsToolBarView.this.mItemClickListeners.onToolBarItemClick(pageSetEntity);
                    }
                }
            };
        }
        view.setOnClickListener(onClickListener);
    }

    protected View getToolBgBtn(View view) {
        return view.findViewById(C1908R.C1911id.iv_icon);
    }

    public void addFixedToolItemView(boolean z, int i, PageSetEntity pageSetEntity, View.OnClickListener onClickListener) {
        View commonItemToolBtn = getCommonItemToolBtn();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.hsv_toolbar.getLayoutParams();
        if (commonItemToolBtn.getId() <= 0) {
            commonItemToolBtn.setId(z ? C1908R.C1911id.jccore_id_toolbar_right : C1908R.C1911id.jccore_id_toolbar_left);
        }
        if (z) {
            layoutParams.addRule(11);
            layoutParams2.addRule(0, commonItemToolBtn.getId());
        } else {
            layoutParams.addRule(9);
            layoutParams2.addRule(1, commonItemToolBtn.getId());
        }
        addView(commonItemToolBtn, layoutParams);
        this.hsv_toolbar.setLayoutParams(layoutParams2);
        initItemToolBtn(commonItemToolBtn, i, pageSetEntity, onClickListener);
    }

    public void addToolItemView(PageSetEntity pageSetEntity) {
        addToolItemView(0, pageSetEntity, null);
    }

    public void addToolItemView(int i, View.OnClickListener onClickListener) {
        addToolItemView(i, null, onClickListener);
    }

    public void addToolItemView(int i, PageSetEntity pageSetEntity, View.OnClickListener onClickListener) {
        View commonItemToolBtn = getCommonItemToolBtn();
        initItemToolBtn(commonItemToolBtn, i, pageSetEntity, onClickListener);
        this.ly_tool.addView(commonItemToolBtn);
        this.mToolBtnList.add(getToolBgBtn(commonItemToolBtn));
    }

    public void setToolBtnSelect(String str) {
        if (!TextUtils.isEmpty(str)) {
            int i = 0;
            for (int i2 = 0; i2 < this.mToolBtnList.size(); i2++) {
                Object tag = this.mToolBtnList.get(i2).getTag(C1908R.C1911id.jccore_id_tag_pageset);
                if (tag == null || !(tag instanceof PageSetEntity) || !str.equals(((PageSetEntity) tag).getUuid())) {
                    this.mToolBtnList.get(i2).setBackgroundResource(C1908R.C1910drawable.jccore_btn_toolbtn_bg);
                } else {
                    this.mToolBtnList.get(i2).setBackgroundColor(getResources().getColor(C1908R.color.jccore_toolbar_btn_select));
                    i = i2;
                }
            }
            scrollToBtnPosition(i);
        }
    }

    protected void scrollToBtnPosition(final int i) {
        if (i < this.ly_tool.getChildCount()) {
            this.hsv_toolbar.post(new Runnable() { // from class: jc.chatinput.emoji.widget.EmoticonsToolBarView.2
                @Override // java.lang.Runnable
                public void run() {
                    int scrollX = EmoticonsToolBarView.this.hsv_toolbar.getScrollX();
                    int left = EmoticonsToolBarView.this.ly_tool.getChildAt(i).getLeft();
                    if (left < scrollX) {
                        EmoticonsToolBarView.this.hsv_toolbar.scrollTo(left, 0);
                        return;
                    }
                    int width = left + EmoticonsToolBarView.this.ly_tool.getChildAt(i).getWidth();
                    int width2 = scrollX + EmoticonsToolBarView.this.hsv_toolbar.getWidth();
                    if (width > width2) {
                        EmoticonsToolBarView.this.hsv_toolbar.scrollTo(width - width2, 0);
                    }
                }
            });
        }
    }

    public void setBtnWidth(int i) {
        this.mBtnWidth = i;
    }

    public void setOnToolBarItemClickListener(OnToolBarItemClickListener onToolBarItemClickListener) {
        this.mItemClickListeners = onToolBarItemClickListener;
    }
}
