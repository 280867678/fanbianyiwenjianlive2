package com.seven.movie.user.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonservice.user.bean.CreationInfo;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.user.C5753R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u001a\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d¨\u0006\u001e"}, m104d2 = {"Lcom/seven/movie/user/widget/MyCreationView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getPersonalNum", "", "num", "", "initView", "", "setCreatorPaddingSize", "setLevelPaddingSize", "setLineParams", "size", "", "rightSize", "setNoPassNum", "setNoRankCreationInfo", "data", "Lcom/seven/movie/commonservice/user/bean/CreationInfo;", "setNum", "setPersonNum", "setRemoveNum", "setShelfNum", "showCreatorInfo", "show", "", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class MyCreationView extends LinearLayout {
    private HashMap _$_findViewCache;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ MyCreationView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyCreationView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.view_my_creation, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
    }

    private final void setShelfNum(int i) {
        TextView tv_shelf = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_shelf);
        Intrinsics.checkNotNullExpressionValue(tv_shelf, "tv_shelf");
        tv_shelf.setText(String.valueOf(i));
    }

    private final void setRemoveNum(int i) {
        TextView tv_remove = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_remove);
        Intrinsics.checkNotNullExpressionValue(tv_remove, "tv_remove");
        tv_remove.setText(String.valueOf(i));
    }

    private final void setNoPassNum(int i) {
        TextView tv_no_pass = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_no_pass);
        Intrinsics.checkNotNullExpressionValue(tv_no_pass, "tv_no_pass");
        tv_no_pass.setText(String.valueOf(i));
    }

    private final void setPersonNum(int i) {
        TextView tv_creation_person = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_creation_person);
        Intrinsics.checkNotNullExpressionValue(tv_creation_person, "tv_creation_person");
        tv_creation_person.setText("");
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_creation_person)).append("已有");
    }

    @NotNull
    public final String getPersonalNum(int i) {
        double d = i;
        Double.isNaN(d);
        String keepNumDigits = MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1);
        Intrinsics.checkNotNullExpressionValue(keepNumDigits, "MoneyUtils.keepNumDigits(num/10000.0,1)");
        return keepNumDigits;
    }

    public final void setNum(@NotNull CreationInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        setShelfNum(data.getUpNum());
        setRemoveNum(data.getDownNum());
        setNoPassNum(data.getReject());
        ((LinearLayout) _$_findCachedViewById(C5753R.C5758id.ll_works)).setOnClickListener(MyCreationView$setNum$1.INSTANCE);
    }

    public final void setNoRankCreationInfo(@NotNull CreationInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        showCreatorInfo(false);
        setNum(data);
        if (data.getCreateLevel() == 0) {
            ((ImageView) _$_findCachedViewById(C5753R.C5758id.iv_creation_info)).setImageResource(C5753R.mipmap.create_creator);
        } else {
            ((ImageView) _$_findCachedViewById(C5753R.C5758id.iv_creation_info)).setImageResource(C5753R.mipmap.create_level);
        }
        ((ImageView) _$_findCachedViewById(C5753R.C5758id.iv_creation_info)).setOnClickListener(MyCreationView$setNoRankCreationInfo$1.INSTANCE);
    }

    private final void setLineParams(float f) {
        setLineParams(f, 0.0f);
    }

    private final void setLineParams(float f, float f2) {
        ImageView iv_line = (ImageView) _$_findCachedViewById(C5753R.C5758id.iv_line);
        Intrinsics.checkNotNullExpressionValue(iv_line, "iv_line");
        ViewGroup.LayoutParams layoutParams = iv_line.getLayoutParams();
        if (layoutParams != null) {
            ((LinearLayout.LayoutParams) layoutParams).setMargins((int) DeviceUtils.dpToPixel(getContext(), f), 0, (int) DeviceUtils.dpToPixel(getContext(), f2), 0);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    private final void setCreatorPaddingSize() {
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_creation_person)).post(new Runnable() { // from class: com.seven.movie.user.widget.MyCreationView$setCreatorPaddingSize$1
            @Override // java.lang.Runnable
            public final void run() {
                float screenWidth = (DeviceUtils.getScreenWidth(MyCreationView.this.getContext()) - (((int) DeviceUtils.dpToPixel(MyCreationView.this.getContext(), 20.0f)) * 2)) - DeviceUtils.dpToPixel(MyCreationView.this.getContext(), 16.0f);
                TextView tv_creation_person = (TextView) MyCreationView.this._$_findCachedViewById(C5753R.C5758id.tv_creation_person);
                Intrinsics.checkNotNullExpressionValue(tv_creation_person, "tv_creation_person");
                float width = screenWidth - tv_creation_person.getWidth();
                LinearLayout ll_size = (LinearLayout) MyCreationView.this._$_findCachedViewById(C5753R.C5758id.ll_size);
                Intrinsics.checkNotNullExpressionValue(ll_size, "ll_size");
                float width2 = width - ll_size.getWidth();
                FrameLayout fl_right = (FrameLayout) MyCreationView.this._$_findCachedViewById(C5753R.C5758id.fl_right);
                Intrinsics.checkNotNullExpressionValue(fl_right, "fl_right");
                float width3 = width2 - fl_right.getWidth();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int i = (int) (width3 / 3);
                layoutParams.leftMargin = i;
                layoutParams.rightMargin = i;
                layoutParams.gravity = 17;
                ImageView iv_line = (ImageView) MyCreationView.this._$_findCachedViewById(C5753R.C5758id.iv_line);
                Intrinsics.checkNotNullExpressionValue(iv_line, "iv_line");
                iv_line.setLayoutParams(layoutParams);
            }
        });
    }

    private final void setLevelPaddingSize() {
        ((TextView) _$_findCachedViewById(C5753R.C5758id.tv_creation_person)).post(new Runnable() { // from class: com.seven.movie.user.widget.MyCreationView$setLevelPaddingSize$1
            @Override // java.lang.Runnable
            public final void run() {
                float dpToPixel = ((int) DeviceUtils.dpToPixel(MyCreationView.this.getContext(), 335.0f)) - DeviceUtils.dpToPixel(MyCreationView.this.getContext(), 16.0f);
                TextView tv_creation_person = (TextView) MyCreationView.this._$_findCachedViewById(C5753R.C5758id.tv_creation_person);
                Intrinsics.checkNotNullExpressionValue(tv_creation_person, "tv_creation_person");
                float width = (dpToPixel - tv_creation_person.getWidth()) - DeviceUtils.dpToPixel(MyCreationView.this.getContext(), 180.0f);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.leftMargin = (int) (width / 3);
                layoutParams.gravity = 17;
                ImageView iv_line = (ImageView) MyCreationView.this._$_findCachedViewById(C5753R.C5758id.iv_line);
                Intrinsics.checkNotNullExpressionValue(iv_line, "iv_line");
                iv_line.setLayoutParams(layoutParams);
            }
        });
    }

    public final void showCreatorInfo(boolean z) {
        LinearLayout ll_creation_info = (LinearLayout) _$_findCachedViewById(C5753R.C5758id.ll_creation_info);
        Intrinsics.checkNotNullExpressionValue(ll_creation_info, "ll_creation_info");
        ll_creation_info.setVisibility(8);
        ImageView iv_creation_info = (ImageView) _$_findCachedViewById(C5753R.C5758id.iv_creation_info);
        Intrinsics.checkNotNullExpressionValue(iv_creation_info, "iv_creation_info");
        iv_creation_info.setVisibility(0);
        TextView tv_creation_person = (TextView) _$_findCachedViewById(C5753R.C5758id.tv_creation_person);
        Intrinsics.checkNotNullExpressionValue(tv_creation_person, "tv_creation_person");
        tv_creation_person.setVisibility(8);
        ImageView iv_line = (ImageView) _$_findCachedViewById(C5753R.C5758id.iv_line);
        Intrinsics.checkNotNullExpressionValue(iv_line, "iv_line");
        iv_line.setVisibility(8);
    }
}
