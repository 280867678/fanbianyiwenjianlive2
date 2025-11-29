package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.R;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import com.scwang.smartrefresh.layout.util.DensityUtil;
import java.text.DateFormat;
import java.util.Date;

public class ClassicsHeader extends InternalClassics<ClassicsHeader> implements RefreshHeader {
    public static final int ID_TEXT_UPDATE = R.id.srl_classics_update;
    public static String REFRESH_HEADER_FAILED;
    public static String REFRESH_HEADER_FINISH;
    public static String REFRESH_HEADER_LOADING;
    public static String REFRESH_HEADER_PULLING;
    public static String REFRESH_HEADER_REFRESHING;
    public static String REFRESH_HEADER_RELEASE;
    public static String REFRESH_HEADER_SECONDARY;
    public static String REFRESH_HEADER_UPDATE;
    protected String KEY_LAST_UPDATE_TIME;
    protected boolean mEnableLastTime;
    protected Date mLastTime;
    protected DateFormat mLastUpdateFormat;
    protected TextView mLastUpdateText;
    protected SharedPreferences mShared;
    protected String mTextFailed;
    protected String mTextFinish;
    protected String mTextLoading;
    protected String mTextPulling;
    protected String mTextRefreshing;
    protected String mTextRelease;
    protected String mTextSecondary;
    protected String mTextUpdate;

    public ClassicsHeader(Context context) {
        this(context, null);
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ClassicsHeader(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r8 = this;
        r8.<init>(r9, r10, r11);
        r11 = "LAST_UPDATE_TIME";
        r8.KEY_LAST_UPDATE_TIME = r11;
        r11 = 1;
        r8.mEnableLastTime = r11;
        r11 = com.scwang.smartrefresh.layout.R.layout.srl_classics_header;
        android.view.View.inflate(r9, r11, r8);
        r11 = com.scwang.smartrefresh.layout.R.id.srl_classics_arrow;
        r11 = r8.findViewById(r11);
        r11 = (android.widget.ImageView) r11;
        r8.mArrowView = r11;
        r0 = com.scwang.smartrefresh.layout.R.id.srl_classics_update;
        r0 = r8.findViewById(r0);
        r0 = (android.widget.TextView) r0;
        r8.mLastUpdateText = r0;
        r1 = com.scwang.smartrefresh.layout.R.id.srl_classics_progress;
        r1 = r8.findViewById(r1);
        r1 = (android.widget.ImageView) r1;
        r8.mProgressView = r1;
        r2 = new com.scwang.smartrefresh.layout.util.DensityUtil;
        r2.<init>();
        r3 = com.scwang.smartrefresh.layout.R.id.srl_classics_title;
        r3 = r8.findViewById(r3);
        r3 = (android.widget.TextView) r3;
        r8.mTitleText = r3;
        r3 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader;
        r10 = r9.obtainStyledAttributes(r10, r3);
        r3 = r11.getLayoutParams();
        r3 = (android.widget.RelativeLayout.LayoutParams) r3;
        r4 = r1.getLayoutParams();
        r4 = (android.widget.RelativeLayout.LayoutParams) r4;
        r5 = new android.widget.LinearLayout$LayoutParams;
        r6 = -2;
        r5.<init>(r6, r6);
        r6 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextTimeMarginTop;
        r7 = 0;
        r7 = r2.dip2px(r7);
        r6 = r10.getDimensionPixelSize(r6, r7);
        r5.topMargin = r6;
        r5 = com.scwang.smartrefresh.layout.R.styleable.ClassicsFooter_srlDrawableMarginRight;
        r6 = 1101004800; // 0x41a00000 float:20.0 double:5.439686476E-315;
        r2 = r2.dip2px(r6);
        r2 = r10.getDimensionPixelSize(r5, r2);
        r4.rightMargin = r2;
        r2 = r4.rightMargin;
        r3.rightMargin = r2;
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlDrawableArrowSize;
        r5 = r3.width;
        r2 = r10.getLayoutDimension(r2, r5);
        r3.width = r2;
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlDrawableArrowSize;
        r5 = r3.height;
        r2 = r10.getLayoutDimension(r2, r5);
        r3.height = r2;
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlDrawableProgressSize;
        r5 = r4.width;
        r2 = r10.getLayoutDimension(r2, r5);
        r4.width = r2;
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlDrawableProgressSize;
        r5 = r4.height;
        r2 = r10.getLayoutDimension(r2, r5);
        r4.height = r2;
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlDrawableSize;
        r5 = r3.width;
        r2 = r10.getLayoutDimension(r2, r5);
        r3.width = r2;
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlDrawableSize;
        r5 = r3.height;
        r2 = r10.getLayoutDimension(r2, r5);
        r3.height = r2;
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlDrawableSize;
        r3 = r4.width;
        r2 = r10.getLayoutDimension(r2, r3);
        r4.width = r2;
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlDrawableSize;
        r3 = r4.height;
        r2 = r10.getLayoutDimension(r2, r3);
        r4.height = r2;
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlFinishDuration;
        r3 = r8.mFinishDuration;
        r2 = r10.getInt(r2, r3);
        r8.mFinishDuration = r2;
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlEnableLastTime;
        r3 = r8.mEnableLastTime;
        r2 = r10.getBoolean(r2, r3);
        r8.mEnableLastTime = r2;
        r2 = com.scwang.smartrefresh.layout.constant.SpinnerStyle.values();
        r3 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlClassicsSpinnerStyle;
        r4 = r8.mSpinnerStyle;
        r4 = r4.ordinal();
        r3 = r10.getInt(r3, r4);
        r2 = r2[r3];
        r8.mSpinnerStyle = r2;
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlDrawableArrow;
        r2 = r10.hasValue(r2);
        r3 = -10066330; // 0xffffffffff666666 float:-3.0625412E38 double:NaN;
        if (r2 == 0) goto L_0x0102;
    L_0x00f6:
        r2 = r8.mArrowView;
        r4 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlDrawableArrow;
        r4 = r10.getDrawable(r4);
        r2.setImageDrawable(r4);
        goto L_0x011d;
    L_0x0102:
        r2 = r8.mArrowView;
        r2 = r2.getDrawable();
        if (r2 != 0) goto L_0x011d;
    L_0x010a:
        r2 = new com.scwang.smartrefresh.layout.internal.ArrowDrawable;
        r2.<init>();
        r8.mArrowDrawable = r2;
        r2 = r8.mArrowDrawable;
        r2.setColor(r3);
        r2 = r8.mArrowView;
        r4 = r8.mArrowDrawable;
        r2.setImageDrawable(r4);
    L_0x011d:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlDrawableProgress;
        r2 = r10.hasValue(r2);
        if (r2 == 0) goto L_0x0131;
    L_0x0125:
        r2 = r8.mProgressView;
        r3 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlDrawableProgress;
        r3 = r10.getDrawable(r3);
        r2.setImageDrawable(r3);
        goto L_0x014c;
    L_0x0131:
        r2 = r8.mProgressView;
        r2 = r2.getDrawable();
        if (r2 != 0) goto L_0x014c;
    L_0x0139:
        r2 = new com.scwang.smartrefresh.layout.internal.ProgressDrawable;
        r2.<init>();
        r8.mProgressDrawable = r2;
        r2 = r8.mProgressDrawable;
        r2.setColor(r3);
        r2 = r8.mProgressView;
        r3 = r8.mProgressDrawable;
        r2.setImageDrawable(r3);
    L_0x014c:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextSizeTitle;
        r2 = r10.hasValue(r2);
        r3 = 0;
        if (r2 == 0) goto L_0x0167;
    L_0x0155:
        r2 = r8.mTitleText;
        r4 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextSizeTitle;
        r5 = 1098907648; // 0x41800000 float:16.0 double:5.42932517E-315;
        r5 = com.scwang.smartrefresh.layout.util.DensityUtil.dp2px(r5);
        r4 = r10.getDimensionPixelSize(r4, r5);
        r4 = (float) r4;
        r2.setTextSize(r3, r4);
    L_0x0167:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextSizeTime;
        r2 = r10.hasValue(r2);
        if (r2 == 0) goto L_0x0181;
    L_0x016f:
        r2 = r8.mLastUpdateText;
        r4 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextSizeTime;
        r5 = 1094713344; // 0x41400000 float:12.0 double:5.408602553E-315;
        r5 = com.scwang.smartrefresh.layout.util.DensityUtil.dp2px(r5);
        r4 = r10.getDimensionPixelSize(r4, r5);
        r4 = (float) r4;
        r2.setTextSize(r3, r4);
    L_0x0181:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlPrimaryColor;
        r2 = r10.hasValue(r2);
        if (r2 == 0) goto L_0x0192;
    L_0x0189:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlPrimaryColor;
        r2 = r10.getColor(r2, r3);
        super.setPrimaryColor(r2);
    L_0x0192:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlAccentColor;
        r2 = r10.hasValue(r2);
        if (r2 == 0) goto L_0x01a3;
    L_0x019a:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlAccentColor;
        r2 = r10.getColor(r2, r3);
        r8.setAccentColor(r2);
    L_0x01a3:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextPulling;
        r2 = r10.hasValue(r2);
        if (r2 == 0) goto L_0x01b4;
    L_0x01ab:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextPulling;
        r2 = r10.getString(r2);
        r8.mTextPulling = r2;
        goto L_0x01c3;
    L_0x01b4:
        r2 = REFRESH_HEADER_PULLING;
        if (r2 == 0) goto L_0x01bb;
    L_0x01b8:
        r8.mTextPulling = r2;
        goto L_0x01c3;
    L_0x01bb:
        r2 = com.scwang.smartrefresh.layout.R.string.srl_header_pulling;
        r2 = r9.getString(r2);
        r8.mTextPulling = r2;
    L_0x01c3:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextLoading;
        r2 = r10.hasValue(r2);
        if (r2 == 0) goto L_0x01d4;
    L_0x01cb:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextLoading;
        r2 = r10.getString(r2);
        r8.mTextLoading = r2;
        goto L_0x01e3;
    L_0x01d4:
        r2 = REFRESH_HEADER_LOADING;
        if (r2 == 0) goto L_0x01db;
    L_0x01d8:
        r8.mTextLoading = r2;
        goto L_0x01e3;
    L_0x01db:
        r2 = com.scwang.smartrefresh.layout.R.string.srl_header_loading;
        r2 = r9.getString(r2);
        r8.mTextLoading = r2;
    L_0x01e3:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextRelease;
        r2 = r10.hasValue(r2);
        if (r2 == 0) goto L_0x01f4;
    L_0x01eb:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextRelease;
        r2 = r10.getString(r2);
        r8.mTextRelease = r2;
        goto L_0x0203;
    L_0x01f4:
        r2 = REFRESH_HEADER_RELEASE;
        if (r2 == 0) goto L_0x01fb;
    L_0x01f8:
        r8.mTextRelease = r2;
        goto L_0x0203;
    L_0x01fb:
        r2 = com.scwang.smartrefresh.layout.R.string.srl_header_release;
        r2 = r9.getString(r2);
        r8.mTextRelease = r2;
    L_0x0203:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextFinish;
        r2 = r10.hasValue(r2);
        if (r2 == 0) goto L_0x0214;
    L_0x020b:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextFinish;
        r2 = r10.getString(r2);
        r8.mTextFinish = r2;
        goto L_0x0223;
    L_0x0214:
        r2 = REFRESH_HEADER_FINISH;
        if (r2 == 0) goto L_0x021b;
    L_0x0218:
        r8.mTextFinish = r2;
        goto L_0x0223;
    L_0x021b:
        r2 = com.scwang.smartrefresh.layout.R.string.srl_header_finish;
        r2 = r9.getString(r2);
        r8.mTextFinish = r2;
    L_0x0223:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextFailed;
        r2 = r10.hasValue(r2);
        if (r2 == 0) goto L_0x0234;
    L_0x022b:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextFailed;
        r2 = r10.getString(r2);
        r8.mTextFailed = r2;
        goto L_0x0243;
    L_0x0234:
        r2 = REFRESH_HEADER_FAILED;
        if (r2 == 0) goto L_0x023b;
    L_0x0238:
        r8.mTextFailed = r2;
        goto L_0x0243;
    L_0x023b:
        r2 = com.scwang.smartrefresh.layout.R.string.srl_header_failed;
        r2 = r9.getString(r2);
        r8.mTextFailed = r2;
    L_0x0243:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextSecondary;
        r2 = r10.hasValue(r2);
        if (r2 == 0) goto L_0x0254;
    L_0x024b:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextSecondary;
        r2 = r10.getString(r2);
        r8.mTextSecondary = r2;
        goto L_0x0263;
    L_0x0254:
        r2 = REFRESH_HEADER_SECONDARY;
        if (r2 == 0) goto L_0x025b;
    L_0x0258:
        r8.mTextSecondary = r2;
        goto L_0x0263;
    L_0x025b:
        r2 = com.scwang.smartrefresh.layout.R.string.srl_header_secondary;
        r2 = r9.getString(r2);
        r8.mTextSecondary = r2;
    L_0x0263:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextRefreshing;
        r2 = r10.hasValue(r2);
        if (r2 == 0) goto L_0x0274;
    L_0x026b:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextRefreshing;
        r2 = r10.getString(r2);
        r8.mTextRefreshing = r2;
        goto L_0x0283;
    L_0x0274:
        r2 = REFRESH_HEADER_REFRESHING;
        if (r2 == 0) goto L_0x027b;
    L_0x0278:
        r8.mTextRefreshing = r2;
        goto L_0x0283;
    L_0x027b:
        r2 = com.scwang.smartrefresh.layout.R.string.srl_header_refreshing;
        r2 = r9.getString(r2);
        r8.mTextRefreshing = r2;
    L_0x0283:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextUpdate;
        r2 = r10.hasValue(r2);
        if (r2 == 0) goto L_0x0294;
    L_0x028b:
        r2 = com.scwang.smartrefresh.layout.R.styleable.ClassicsHeader_srlTextUpdate;
        r2 = r10.getString(r2);
        r8.mTextUpdate = r2;
        goto L_0x02a3;
    L_0x0294:
        r2 = REFRESH_HEADER_UPDATE;
        if (r2 == 0) goto L_0x029b;
    L_0x0298:
        r8.mTextUpdate = r2;
        goto L_0x02a3;
    L_0x029b:
        r2 = com.scwang.smartrefresh.layout.R.string.srl_header_update;
        r2 = r9.getString(r2);
        r8.mTextUpdate = r2;
    L_0x02a3:
        r2 = new java.text.SimpleDateFormat;
        r4 = r8.mTextUpdate;
        r5 = java.util.Locale.getDefault();
        r2.<init>(r4, r5);
        r8.mLastUpdateFormat = r2;
        r10.recycle();
        r10 = r1.animate();
        r2 = new android.view.animation.LinearInterpolator;
        r2.<init>();
        r10.setInterpolator(r2);
        r10 = r8.mEnableLastTime;
        r2 = 8;
        if (r10 == 0) goto L_0x02c7;
    L_0x02c5:
        r10 = 0;
        goto L_0x02c9;
    L_0x02c7:
        r10 = 8;
    L_0x02c9:
        r0.setVisibility(r10);
        r10 = r8.mTitleText;
        r0 = r8.isInEditMode();
        if (r0 == 0) goto L_0x02d7;
    L_0x02d4:
        r0 = r8.mTextRefreshing;
        goto L_0x02d9;
    L_0x02d7:
        r0 = r8.mTextPulling;
    L_0x02d9:
        r10.setText(r0);
        r10 = r8.isInEditMode();
        if (r10 == 0) goto L_0x02e6;
    L_0x02e2:
        r11.setVisibility(r2);
        goto L_0x02e9;
    L_0x02e6:
        r1.setVisibility(r2);
    L_0x02e9:
        r10 = r9 instanceof androidx.fragment.app.FragmentActivity;	 Catch:{ all -> 0x030b }
        if (r10 == 0) goto L_0x030b;	 Catch:{ all -> 0x030b }
    L_0x02ed:
        r10 = r9;	 Catch:{ all -> 0x030b }
        r10 = (androidx.fragment.app.FragmentActivity) r10;	 Catch:{ all -> 0x030b }
        r10 = r10.getSupportFragmentManager();	 Catch:{ all -> 0x030b }
        if (r10 == 0) goto L_0x030b;	 Catch:{ all -> 0x030b }
    L_0x02f6:
        r10 = r10.getFragments();	 Catch:{ all -> 0x030b }
        if (r10 == 0) goto L_0x030b;	 Catch:{ all -> 0x030b }
    L_0x02fc:
        r10 = r10.size();	 Catch:{ all -> 0x030b }
        if (r10 <= 0) goto L_0x030b;	 Catch:{ all -> 0x030b }
    L_0x0302:
        r10 = new java.util.Date;	 Catch:{ all -> 0x030b }
        r10.<init>();	 Catch:{ all -> 0x030b }
        r8.setLastUpdateTime(r10);	 Catch:{ all -> 0x030b }
        return;
    L_0x030b:
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r11 = r8.KEY_LAST_UPDATE_TIME;
        r10.append(r11);
        r11 = r9.getClass();
        r11 = r11.getName();
        r10.append(r11);
        r10 = r10.toString();
        r8.KEY_LAST_UPDATE_TIME = r10;
        r10 = "ClassicsHeader";
        r9 = r9.getSharedPreferences(r10, r3);
        r8.mShared = r9;
        r9 = new java.util.Date;
        r10 = r8.mShared;
        r11 = r8.KEY_LAST_UPDATE_TIME;
        r0 = java.lang.System.currentTimeMillis();
        r10 = r10.getLong(r11, r0);
        r9.<init>(r10);
        r8.setLastUpdateTime(r9);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.header.ClassicsHeader.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        if (z) {
            this.mTitleText.setText(this.mTextFinish);
            if (this.mLastTime != null) {
                setLastUpdateTime(new Date());
            }
        } else {
            this.mTitleText.setText(this.mTextFailed);
        }
        return super.onFinish(refreshLayout, z);
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        refreshLayout = this.mArrowView;
        refreshState = this.mLastUpdateText;
        int i = 8;
        switch (ClassicsHeader$1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState[refreshState2.ordinal()]) {
            case 1:
                if (this.mEnableLastTime != null) {
                    i = 0;
                }
                refreshState.setVisibility(i);
                break;
            case 2:
                break;
            case 3:
            case 4:
                this.mTitleText.setText(this.mTextRefreshing);
                refreshLayout.setVisibility(8);
                return;
            case 5:
                this.mTitleText.setText(this.mTextRelease);
                refreshLayout.animate().rotation(180.0f);
                return;
            case 6:
                this.mTitleText.setText(this.mTextSecondary);
                refreshLayout.animate().rotation(0.0f);
                return;
            case 7:
                refreshLayout.setVisibility(8);
                if (this.mEnableLastTime != null) {
                    i = 4;
                }
                refreshState.setVisibility(i);
                this.mTitleText.setText(this.mTextLoading);
                return;
            default:
                return;
        }
        this.mTitleText.setText(this.mTextPulling);
        refreshLayout.setVisibility(0);
        refreshLayout.animate().rotation(0.0f);
    }

    public ClassicsHeader setLastUpdateTime(Date date) {
        this.mLastTime = date;
        this.mLastUpdateText.setText(this.mLastUpdateFormat.format(date));
        if (!(this.mShared == null || isInEditMode())) {
            this.mShared.edit().putLong(this.KEY_LAST_UPDATE_TIME, date.getTime()).apply();
        }
        return this;
    }

    public ClassicsHeader setTimeFormat(DateFormat dateFormat) {
        this.mLastUpdateFormat = dateFormat;
        dateFormat = this.mLastTime;
        if (dateFormat != null) {
            this.mLastUpdateText.setText(this.mLastUpdateFormat.format(dateFormat));
        }
        return this;
    }

    public ClassicsHeader setLastUpdateText(CharSequence charSequence) {
        this.mLastTime = null;
        this.mLastUpdateText.setText(charSequence);
        return this;
    }

    public ClassicsHeader setAccentColor(@ColorInt int i) {
        this.mLastUpdateText.setTextColor((16777215 & i) | -872415232);
        return (ClassicsHeader) super.setAccentColor(i);
    }

    public ClassicsHeader setEnableLastTime(boolean z) {
        View view = this.mLastUpdateText;
        this.mEnableLastTime = z;
        view.setVisibility(z ? false : true);
        z = this.mRefreshKernel;
        if (z) {
            z.requestRemeasureHeightFor(this);
        }
        return this;
    }

    public ClassicsHeader setTextSizeTime(float f) {
        this.mLastUpdateText.setTextSize(f);
        f = this.mRefreshKernel;
        if (f != null) {
            f.requestRemeasureHeightFor(this);
        }
        return this;
    }

    public ClassicsHeader setTextTimeMarginTop(float f) {
        View view = this.mLastUpdateText;
        MarginLayoutParams marginLayoutParams = (MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin = DensityUtil.dp2px(f);
        view.setLayoutParams(marginLayoutParams);
        return this;
    }
}
