package com.one.tomato.mvp.ui.post.item;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.R$id;
import com.one.tomato.entity.TopicHomeBean;
import com.one.tomato.mvp.ui.post.adapter.PostTopicItemAdapter;
import com.one.tomato.mvp.ui.topic.view.TopicDetailActivity;
import com.one.tomato.mvp.ui.topic.view.TopicHomeActivity;
import com.one.tomato.thirdpart.recyclerview.BetterHorScrollRecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.TypeCastException;

/* compiled from: PostTopicItem.kt */
/* loaded from: classes3.dex */
public final class PostTopicItem extends RelativeLayout {
    private HashMap _$_findViewCache;
    private PostTopicItemAdapter adapter;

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

    public PostTopicItem(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.item_topic_view, this);
        initRecyclerView();
    }

    public final PostTopicItemAdapter getAdapter() {
        return this.adapter;
    }

    public final void setAdapter(PostTopicItemAdapter postTopicItemAdapter) {
        this.adapter = postTopicItemAdapter;
    }

    private final void initRecyclerView() {
        BetterHorScrollRecyclerView betterHorScrollRecyclerView = (BetterHorScrollRecyclerView) _$_findCachedViewById(R$id.topic_better_recycler);
        if (betterHorScrollRecyclerView != null) {
            betterHorScrollRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        this.adapter = new PostTopicItemAdapter(getContext(), (BetterHorScrollRecyclerView) _$_findCachedViewById(R$id.topic_better_recycler));
        BetterHorScrollRecyclerView betterHorScrollRecyclerView2 = (BetterHorScrollRecyclerView) _$_findCachedViewById(R$id.topic_better_recycler);
        if (betterHorScrollRecyclerView2 != null) {
            betterHorScrollRecyclerView2.setAdapter(this.adapter);
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_topic_more);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.post.item.PostTopicItem$initRecyclerView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TopicHomeActivity.Companion.startAct(PostTopicItem.this.getContext());
                }
            });
        }
        PostTopicItemAdapter postTopicItemAdapter = this.adapter;
        if (postTopicItemAdapter != null) {
            postTopicItemAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.tomato.mvp.ui.post.item.PostTopicItem$initRecyclerView$2
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    TopicDetailActivity.Companion companion = TopicDetailActivity.Companion;
                    Context context = PostTopicItem.this.getContext();
                    Object item = baseQuickAdapter != null ? baseQuickAdapter.getItem(i) : null;
                    if (item != null) {
                        companion.startAct(context, (TopicHomeBean) item);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.TopicHomeBean");
                }
            });
        }
    }

    public final void setData(ArrayList<TopicHomeBean> arrayList) {
        if (!(arrayList == null || arrayList.isEmpty())) {
            PostTopicItemAdapter postTopicItemAdapter = this.adapter;
            if (postTopicItemAdapter != null) {
                postTopicItemAdapter.setNewData(arrayList);
            }
            PostTopicItemAdapter postTopicItemAdapter2 = this.adapter;
            if (postTopicItemAdapter2 != null) {
                postTopicItemAdapter2.setEnableLoadMore(false);
            }
        }
    }
}
