package com.seven.movie.user.mvp.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.user.bean.QuestionQAp;
import com.seven.movie.commonservice.user.bean.Questionp;
import com.seven.movie.user.C5753R;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/user/mvp/adapter/QuestionAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/user/bean/QuestionQAp;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "hlwBaseViewHolder", "data", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class QuestionAdapter extends HLWBaseAdapter<QuestionQAp, HLWBaseViewHolder> {
    public QuestionAdapter() {
        super(C5753R.C5760layout.item_question);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable QuestionQAp questionQAp) {
        RecyclerView recyclerView;
        List<Questionp> list = null;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C5753R.C5758id.tv_title, questionQAp != null ? questionQAp.getName() : null);
        }
        if (hLWBaseViewHolder != null) {
            recyclerView = (RecyclerView) hLWBaseViewHolder.getView(C5753R.C5758id.rv_list);
        } else {
            recyclerView = null;
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        }
        QuestionItemAdapter questionItemAdapter = new QuestionItemAdapter();
        if (recyclerView != null) {
            recyclerView.setAdapter(questionItemAdapter);
        }
        if (questionQAp != null) {
            list = questionQAp.getContentVoList();
        }
        questionItemAdapter.setNewData(list);
    }
}
