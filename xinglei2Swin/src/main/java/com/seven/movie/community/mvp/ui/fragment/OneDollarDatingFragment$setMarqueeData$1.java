package com.seven.movie.community.mvp.ui.fragment;

import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider.-CC;
import com.seven.movie.commonservice.community.bean.ActivityMarqueep;
import com.seven.movie.community.R;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "data", "Lcom/seven/movie/commonservice/community/bean/ActivityMarqueep;", "kotlin.jvm.PlatformType", "itemView", "Landroid/view/View;", "<anonymous parameter 2>", "", "setUpItem"}, k = 3, mv = {1, 4, 0})
final class OneDollarDatingFragment$setMarqueeData$1<T> implements MarqueeProvider<ActivityMarqueep> {
    final /* synthetic */ OneDollarDatingFragment this$0;

    OneDollarDatingFragment$setMarqueeData$1(OneDollarDatingFragment oneDollarDatingFragment) {
        this.this$0 = oneDollarDatingFragment;
    }

    public /* synthetic */ View providerItemView() {
        return -CC.$default$providerItemView(this);
    }

    public final void setUpItem(ActivityMarqueep activityMarqueep, View view, int i) {
        if (view != null) {
            TextView textView = (TextView) view;
            if (textView != null) {
                textView.setTextColor(ContextCompat.getColor(this.this$0.mContext, R.color.text_title));
            }
            textView.setText("");
            textView.append(TextStyleUtils.specifyColorAndBoldStyle(this.this$0.mContext, activityMarqueep.getNickName(), R.color.text_title));
            textView.append(" 在 ");
            textView.append(TextStyleUtils.specifyColorAndBoldStyle(this.this$0.mContext, activityMarqueep.getActName(), R.color.text_title));
            textView.append(" 场,投入了 ");
            textView.append(TextStyleUtils.specifyColorAndBoldStyle(this.this$0.mContext, String.valueOf(activityMarqueep.getBettingAmount() / 100), R.color.text_title));
            textView.append(" 元 ");
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }
}
