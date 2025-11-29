package com.seven.movie.community.mvp.p073ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.widget.EllipsizeTextView;
import com.seven.movie.community.C4334R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aR\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/CommunityEditItemView;", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "linearMsg", "Landroid/widget/RelativeLayout;", "getLinearMsg", "()Landroid/widget/RelativeLayout;", "setLinearMsg", "(Landroid/widget/RelativeLayout;)V", "textReason", "Landroid/widget/TextView;", "getTextReason", "()Landroid/widget/TextView;", "setTextReason", "(Landroid/widget/TextView;)V", "textStatus", "getTextStatus", "setTextStatus", "initView", "", "setReasonVisible", "visible", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.CommunityEditItemView */
/* loaded from: classes11.dex */
public final class CommunityEditItemView extends CommunityItemView {
    private HashMap _$_findViewCache;
    @NotNull
    public RelativeLayout linearMsg;
    @NotNull
    public TextView textReason;
    @NotNull
    public TextView textStatus;

    @Override // com.seven.movie.community.mvp.p073ui.widget.CommunityItemView
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.seven.movie.community.mvp.p073ui.widget.CommunityItemView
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityEditItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CommunityEditItemView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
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

    @Override // com.seven.movie.community.mvp.p073ui.widget.CommunityItemView
    public void initView() {
        setEdit(true);
        super.initView();
        LinearLayout ll_community_user = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_community_user);
        Intrinsics.checkNotNullExpressionValue(ll_community_user, "ll_community_user");
        View v_community_divider = _$_findCachedViewById(C4334R.C4339id.v_community_divider);
        Intrinsics.checkNotNullExpressionValue(v_community_divider, "v_community_divider");
        LinearLayout ll_community_opera = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_community_opera);
        Intrinsics.checkNotNullExpressionValue(ll_community_opera, "ll_community_opera");
        setVisible(8, ll_community_user, v_community_divider, ll_community_opera);
        this.linearMsg = new RelativeLayout(getContext());
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_community_item);
        RelativeLayout relativeLayout = this.linearMsg;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearMsg");
        }
        linearLayout.addView(relativeLayout, 0, new FrameLayout.LayoutParams(-1, (int) DeviceUtils.dpToPixel(getContext(), 46.0f)));
        this.textStatus = new TextView(getContext());
        TextView textView = this.textStatus;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textStatus");
        }
        TextViewCompat.setTextAppearance(textView, C4334R.C4342style.text_66_16_bold);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15, -1);
        RelativeLayout relativeLayout2 = this.linearMsg;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearMsg");
        }
        TextView textView2 = this.textStatus;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textStatus");
        }
        relativeLayout2.addView(textView2, layoutParams);
        this.textReason = new TextView(getContext());
        TextView textView3 = this.textReason;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textReason");
        }
        TextViewCompat.setTextAppearance(textView3, C4334R.C4342style.text_red_15_bold);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(11, -1);
        layoutParams2.addRule(15, -1);
        RelativeLayout relativeLayout3 = this.linearMsg;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearMsg");
        }
        TextView textView4 = this.textReason;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textReason");
        }
        relativeLayout3.addView(textView4, layoutParams2);
        View view = new View(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, (int) DeviceUtils.dpToPixel(getContext(), 0.5f));
        view.setBackgroundColor(ContextCompat.getColor(getContext(), C4334R.C4337color.color_e5e5e5));
        layoutParams3.addRule(12, -1);
        RelativeLayout relativeLayout4 = this.linearMsg;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearMsg");
        }
        relativeLayout4.addView(view, layoutParams3);
        RelativeLayout relativeLayout5 = this.linearMsg;
        if (relativeLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearMsg");
        }
        relativeLayout5.setVisibility(8);
    }

    public final void setReasonVisible(boolean z) {
        int i;
        RelativeLayout relativeLayout = this.linearMsg;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearMsg");
        }
        relativeLayout.setVisibility(z ? 0 : 8);
        if (z) {
            setPadding(0, 0, 0, 0);
            TextView tv_community_title = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_title);
            Intrinsics.checkNotNullExpressionValue(tv_community_title, "tv_community_title");
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_title)).setPadding(0, tv_community_title.getVisibility() == 0 ? (int) DeviceUtils.dpToPixel(getContext(), 10.0f) : 0, 0, 0);
            EllipsizeTextView tv_community_text = (EllipsizeTextView) _$_findCachedViewById(C4334R.C4339id.tv_community_text);
            Intrinsics.checkNotNullExpressionValue(tv_community_text, "tv_community_text");
            if (tv_community_text.getVisibility() == 0) {
                TextView tv_community_title2 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_community_title);
                Intrinsics.checkNotNullExpressionValue(tv_community_title2, "tv_community_title");
                if (tv_community_title2.getVisibility() == 8) {
                    i = (int) DeviceUtils.dpToPixel(getContext(), 10.0f);
                    ((EllipsizeTextView) _$_findCachedViewById(C4334R.C4339id.tv_community_text)).setPadding(0, i, 0, 0);
                    return;
                }
            }
            i = 0;
            ((EllipsizeTextView) _$_findCachedViewById(C4334R.C4339id.tv_community_text)).setPadding(0, i, 0, 0);
            return;
        }
        setPadding(0, (int) DeviceUtils.dpToPixel(getContext(), 16.0f), 0, 0);
    }
}
