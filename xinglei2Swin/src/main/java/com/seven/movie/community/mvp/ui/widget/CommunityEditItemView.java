package com.seven.movie.community.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.widget.EllipsizeTextView;
import com.seven.movie.community.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aR\u001a\u0010\u0007\u001a\u00020\bX.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/CommunityEditItemView;", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "linearMsg", "Landroid/widget/RelativeLayout;", "getLinearMsg", "()Landroid/widget/RelativeLayout;", "setLinearMsg", "(Landroid/widget/RelativeLayout;)V", "textReason", "Landroid/widget/TextView;", "getTextReason", "()Landroid/widget/TextView;", "setTextReason", "(Landroid/widget/TextView;)V", "textStatus", "getTextStatus", "setTextStatus", "initView", "", "setReasonVisible", "visible", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityEditItemView extends CommunityItemView {
    private HashMap _$_findViewCache;
    @NotNull
    public RelativeLayout linearMsg;
    @NotNull
    public TextView textReason;
    @NotNull
    public TextView textStatus;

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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public CommunityEditItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
    }

    public /* synthetic */ CommunityEditItemView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    @NotNull
    public final RelativeLayout getLinearMsg() {
        RelativeLayout relativeLayout = this.linearMsg;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearMsg");
        }
        return relativeLayout;
    }

    public final void setLinearMsg(@NotNull RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.linearMsg = relativeLayout;
    }

    @NotNull
    public final TextView getTextStatus() {
        TextView textView = this.textStatus;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textStatus");
        }
        return textView;
    }

    public final void setTextStatus(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.textStatus = textView;
    }

    @NotNull
    public final TextView getTextReason() {
        TextView textView = this.textReason;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textReason");
        }
        return textView;
    }

    public final void setTextReason(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.textReason = textView;
    }

    public void initView() {
        setEdit(true);
        super.initView();
        r1 = new View[3];
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_community_user);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_community_user");
        r1[0] = linearLayout;
        View _$_findCachedViewById = _$_findCachedViewById(R.id.v_community_divider);
        Intrinsics.checkNotNullExpressionValue(_$_findCachedViewById, "v_community_divider");
        r1[1] = _$_findCachedViewById;
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.ll_community_opera);
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "ll_community_opera");
        r1[2] = linearLayout2;
        setVisible(8, r1);
        this.linearMsg = new RelativeLayout(getContext());
        LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(R.id.ll_community_item);
        _$_findCachedViewById = this.linearMsg;
        String str = "linearMsg";
        if (_$_findCachedViewById == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        linearLayout3.addView(_$_findCachedViewById, 0, new LayoutParams(-1, (int) DeviceUtils.dpToPixel(getContext(), 46.0f)));
        this.textStatus = new TextView(getContext());
        TextView textView = this.textStatus;
        String str2 = "textStatus";
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        TextViewCompat.setTextAppearance(textView, R.style.text_66_16_bold);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15, -1);
        RelativeLayout relativeLayout = this.linearMsg;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        View view = this.textStatus;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        relativeLayout.addView(view, layoutParams);
        this.textReason = new TextView(getContext());
        textView = this.textReason;
        str2 = "textReason";
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        TextViewCompat.setTextAppearance(textView, R.style.text_red_15_bold);
        layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11, -1);
        layoutParams.addRule(15, -1);
        RelativeLayout relativeLayout2 = this.linearMsg;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        View view2 = this.textReason;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        relativeLayout2.addView(view2, layoutParams);
        View view3 = new View(getContext());
        ViewGroup.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, (int) DeviceUtils.dpToPixel(getContext(), 0.5f));
        view3.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.color_e5e5e5));
        layoutParams2.addRule(12, -1);
        RelativeLayout relativeLayout3 = this.linearMsg;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        relativeLayout3.addView(view3, layoutParams2);
        RelativeLayout relativeLayout4 = this.linearMsg;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        relativeLayout4.setVisibility(8);
    }

    public final void setReasonVisible(boolean z) {
        RelativeLayout relativeLayout = this.linearMsg;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearMsg");
        }
        relativeLayout.setVisibility(z ? 0 : 8);
        if (z) {
            setPadding(0, 0, 0, 0);
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_community_title);
            String str = "tv_community_title";
            Intrinsics.checkNotNullExpressionValue(textView, str);
            ((TextView) _$_findCachedViewById(R.id.tv_community_title)).setPadding(0, !textView.getVisibility() ? (int) DeviceUtils.dpToPixel(getContext(), 10.0f) : false, 0, 0);
            EllipsizeTextView ellipsizeTextView = (EllipsizeTextView) _$_findCachedViewById(R.id.tv_community_text);
            Intrinsics.checkNotNullExpressionValue(ellipsizeTextView, "tv_community_text");
            if (!ellipsizeTextView.getVisibility()) {
                textView = (TextView) _$_findCachedViewById(R.id.tv_community_title);
                Intrinsics.checkNotNullExpressionValue(textView, str);
                if (textView.getVisibility()) {
                    z = (int) DeviceUtils.dpToPixel(getContext(), 10.0f);
                    ((EllipsizeTextView) _$_findCachedViewById(R.id.tv_community_text)).setPadding(0, z, 0, 0);
                    return;
                }
            }
            z = false;
            ((EllipsizeTextView) _$_findCachedViewById(R.id.tv_community_text)).setPadding(0, z, 0, 0);
            return;
        }
        setPadding(0, (int) DeviceUtils.dpToPixel(getContext(), 16.0f), 0, 0);
    }
}
