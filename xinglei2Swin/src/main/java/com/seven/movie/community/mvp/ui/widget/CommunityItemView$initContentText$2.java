package com.seven.movie.community.mvp.ui.widget;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/seven/movie/community/mvp/ui/widget/CommunityItemView$initContentText$2", "Landroid/text/style/ClickableSpan;", "onClick", "", "widget", "Landroid/view/View;", "updateDrawState", "ds", "Landroid/text/TextPaint;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityItemView$initContentText$2 extends ClickableSpan {
    final /* synthetic */ CommunityItemView this$0;

    CommunityItemView$initContentText$2(CommunityItemView communityItemView) {
        this.this$0 = communityItemView;
    }

    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "widget");
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            Context context = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            textView.setHighlightColor(context.getResources().getColor(17170445));
        }
        view = this.this$0.getClickListener();
        if (view != null) {
            view.onPlayerDetail();
        }
    }

    public void updateDrawState(@NotNull TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "ds");
        super.updateDrawState(textPaint);
        textPaint.clearShadowLayer();
        textPaint.setColor(ContextCompat.getColor(this.this$0.getContext(), R.color.color_theme1));
    }
}
