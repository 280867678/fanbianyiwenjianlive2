package com.slzhibo.library.ui.adapter;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SearchKeywordAdapter extends BaseQuickAdapter<LabelEntity, BaseViewHolder> {
    private String keyWord;

    public SearchKeywordAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, LabelEntity labelEntity) {
        baseViewHolder.setText(R.id.tv_keyword, getTextHighLightByMatcher(getKeyWord(), labelEntity.keyword, false));
    }

    private String getKeyWord() {
        return this.keyWord;
    }

    public void setKeyWord(String str) {
        this.keyWord = str;
    }

    private SpannableString getTextHighLightByMatcher(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2)) {
            return new SpannableString(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        if (z) {
            z = new StringBuilder();
            z.append("ID：");
            z.append(str2);
            str2 = z.toString();
        }
        z = new SpannableString(str2);
        if (TextUtils.isEmpty(str) != null) {
            return z;
        }
        for (str2 = null; str2 < str.length(); str2++) {
            Matcher matcher = Pattern.compile(String.valueOf(str.charAt(str2)), 2).matcher(z);
            while (matcher.find()) {
                z.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R.color.fq_colorPrimary)), matcher.start(), matcher.end(), 33);
            }
        }
        return z;
    }
}
