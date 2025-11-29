package com.one.cucumber.adapter.square;

import android.annotation.SuppressLint;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.one.cucumber.adapter.square.holder.BaseSquareViewHolder;
import com.one.cucumber.adapter.square.holder.EssayViewHolder;
import com.one.cucumber.adapter.square.holder.GifViewHolder;
import com.one.cucumber.adapter.square.holder.GraphicViewHolder;
import com.one.cucumber.adapter.square.holder.HotShortVideoViewHolder;
import com.one.cucumber.adapter.square.holder.TopPostViewHolder;
import com.one.cucumber.adapter.square.holder.TopicViewHolder;
import com.one.cucumber.adapter.square.holder.VideoViewHolder;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.entity.event.AttentionChangedEvent;
import com.one.cucumber.recycler.ListRecyclerAdapter;
import com.one.cucumber.utils.C10624ag;
import java.util.List;

/* loaded from: classes4.dex */
public class SquareAdapter extends ListRecyclerAdapter<SquareBean, BaseSquareViewHolder> {

    /* renamed from: com.one.cucumber.adapter.square.SquareAdapter$a */
    /* loaded from: classes4.dex */
    public static class C8783a {

        /* renamed from: a */
        public static final String f28568a = "attention_changed";

        /* renamed from: b */
        public static final String f28569b = "favorite_changed";

        /* renamed from: c */
        public static final String f28570c = "download_changed";
    }

    /* renamed from: com.one.cucumber.adapter.square.SquareAdapter$b */
    /* loaded from: classes4.dex */
    public static class C8784b {

        /* renamed from: a */
        public static final int f28571a = 2;

        /* renamed from: b */
        public static final int f28572b = 3;

        /* renamed from: c */
        public static final int f28573c = 4;

        /* renamed from: d */
        public static final int f28574d = 5;

        /* renamed from: e */
        public static final int f28575e = 6;

        /* renamed from: f */
        public static final int f28576f = 7;

        /* renamed from: g */
        public static final int f28577g = 10;

        /* renamed from: h */
        public static final int f28578h = 11;

        /* renamed from: i */
        public static final int f28579i = -1;

        /* renamed from: j */
        public static final int f28580j = -2;

        /* renamed from: k */
        public static final int f28581k = -3;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public /* synthetic */ void onBindViewHolder(@AbstractC0208af RecyclerView.ViewHolder viewHolder, int i, @AbstractC0208af List list) {
        m41615a((BaseSquareViewHolder) viewHolder, i, (List<Object>) list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo38040a(@AbstractC0208af BaseSquareViewHolder baseSquareViewHolder, int i, SquareBean squareBean) {
        baseSquareViewHolder.mo41580a(squareBean, i);
    }

    /* renamed from: a */
    public void m41615a(@AbstractC0208af BaseSquareViewHolder baseSquareViewHolder, int i, @AbstractC0208af List<Object> list) {
        boolean z = false;
        if (!list.isEmpty()) {
            for (Object obj : list) {
                if (baseSquareViewHolder.mo41579a(mo40616b(i), obj, i)) {
                    z = true;
                }
            }
        }
        if (!z) {
            super.onBindViewHolder(baseSquareViewHolder, i, list);
        }
    }

    @AbstractC0208af
    /* renamed from: a */
    public BaseSquareViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        if (i == -3) {
            return new TopPostViewHolder(this, viewGroup);
        }
        if (i == -2) {
            return new TopicViewHolder(this, viewGroup);
        }
        if (i == -1) {
            return new HotShortVideoViewHolder(this, viewGroup);
        }
        if (i == 2) {
            return new GifViewHolder(this, viewGroup, false);
        }
        if (i != 7) {
            if (i == 4) {
                return new GifViewHolder(this, viewGroup, true);
            }
            if (i == 5) {
                return new VideoViewHolder(this, viewGroup, true);
            }
            if (i == 10) {
                return new EssayViewHolder(this, viewGroup);
            }
            if (i != 11) {
                return new GraphicViewHolder(this, viewGroup);
            }
        }
        return new VideoViewHolder(this, viewGroup, false);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return mo40616b(i).getType();
    }

    /* renamed from: a */
    public void m41614a(AttentionChangedEvent attentionChangedEvent) {
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            if (TextUtils.equals(mo40616b(i).getMyInviteCode(), attentionChangedEvent.getInviteCode())) {
                mo40616b(i).setHasAtten(attentionChangedEvent.attention());
                notifyItemChanged(i, C8783a.f28568a);
                return;
            }
        }
    }

    @SuppressLint({"LogNotTimber"})
    /* renamed from: a */
    private void m41613a(String str) {
        C10624ag.m36657b("SquareAdapter", str);
    }
}
