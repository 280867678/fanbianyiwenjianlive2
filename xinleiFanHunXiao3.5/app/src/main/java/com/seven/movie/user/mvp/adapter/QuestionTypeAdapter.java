package com.seven.movie.user.mvp.adapter;

import android.widget.CheckedTextView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.user.bean.QaCfTypeList;
import com.seven.movie.user.C5753R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0014J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/user/mvp/adapter/QuestionTypeAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "clearSelectData", "", "convert", "holder", "data", "selectData", "position", "", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class QuestionTypeAdapter extends HLWBaseAdapter<QaCfTypeList, HLWBaseViewHolder> {
    public QuestionTypeAdapter() {
        super(C5753R.C5760layout.item_question_type);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable QaCfTypeList qaCfTypeList) {
        String str;
        CheckedTextView checkedTextView = hLWBaseViewHolder != null ? (CheckedTextView) hLWBaseViewHolder.getView(C5753R.C5758id.tv_agree_download) : null;
        if (checkedTextView != null) {
            checkedTextView.setChecked(qaCfTypeList != null ? qaCfTypeList.getSelect() : false);
        }
        if (checkedTextView != null) {
            if (qaCfTypeList == null || (str = qaCfTypeList.getCfName()) == null) {
                str = "";
            }
            checkedTextView.setText(str);
        }
    }

    public final void clearSelectData() {
        List<QaCfTypeList> data = getData();
        Intrinsics.checkNotNullExpressionValue(data, "data");
        for (QaCfTypeList qaCfTypeList : data) {
            if (qaCfTypeList.getSelect()) {
                qaCfTypeList.setSelect(false);
            }
        }
    }

    public final void selectData(int i) {
        clearSelectData();
        int size = getData().size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 == i) {
                getData().get(i2).setSelect(true);
                return;
            }
        }
    }
}
