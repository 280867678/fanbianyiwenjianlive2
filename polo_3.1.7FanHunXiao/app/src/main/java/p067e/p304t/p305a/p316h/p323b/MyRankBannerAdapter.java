package p067e.p304t.p305a.p316h.p323b;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.p018ui.activity.home.RankingNewActivity;
import com.slzhibo.library.p018ui.adapter.RankEnterAvatarsAdapter;
import com.slzhibo.library.p018ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p328f.p352k.p366l.AbstractView$OnClickListenerC5818d;

/* renamed from: e.t.a.h.b.i */
/* loaded from: classes2.dex */
public class MyRankBannerAdapter implements BGABanner.AbstractC2868b<View, String> {

    /* renamed from: a */
    public Context f18025a;

    /* renamed from: b */
    public List<IndexRankEntity> f18026b;

    /* compiled from: MyRankBannerAdapter.java */
    /* renamed from: e.t.a.h.b.i$a */
    /* loaded from: classes2.dex */
    public class C5123a extends AbstractView$OnClickListenerC5818d {

        /* renamed from: d */
        public final /* synthetic */ String f18027d;

        public C5123a(String str) {
            this.f18027d = str;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p366l.AbstractView$OnClickListenerC5818d
        /* renamed from: a */
        public void mo2692a(View view) {
            Intent intent = new Intent(MyRankBannerAdapter.this.f18025a, RankingNewActivity.class);
            intent.putExtra(ConstantUtils.RESULT_FLAG, MyRankBannerAdapter.this.m4295a(this.f18027d));
            intent.putStringArrayListExtra(ConstantUtils.RESULT_ITEM, MyRankBannerAdapter.this.m4301a());
            MyRankBannerAdapter.this.f18025a.startActivity(intent);
        }
    }

    /* compiled from: MyRankBannerAdapter.java */
    /* renamed from: e.t.a.h.b.i$b */
    /* loaded from: classes2.dex */
    public class C5124b extends AbstractView$OnClickListenerC5818d {

        /* renamed from: d */
        public final /* synthetic */ String f18029d;

        public C5124b(String str) {
            this.f18029d = str;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p366l.AbstractView$OnClickListenerC5818d
        /* renamed from: a */
        public void mo2692a(View view) {
            Intent intent = new Intent(MyRankBannerAdapter.this.f18025a, RankingNewActivity.class);
            intent.putExtra(ConstantUtils.RESULT_FLAG, MyRankBannerAdapter.this.m4295a(this.f18029d));
            intent.putStringArrayListExtra(ConstantUtils.RESULT_ITEM, MyRankBannerAdapter.this.m4301a());
            MyRankBannerAdapter.this.f18025a.startActivity(intent);
        }
    }

    public MyRankBannerAdapter(List<IndexRankEntity> list, Context context) {
        this.f18025a = context;
        this.f18026b = list;
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m4294b(View view, View view2, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        view.performClick();
        return false;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo3191a(BGABanner bGABanner, View view, @Nullable String str, int i) {
        m4300a(view, i);
    }

    /* renamed from: b */
    public final String m4292b(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == -1309357992) {
            if (str.equals(ConstantUtils.RANK_TYPE_EXPENSE)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != -1184259671) {
            if (hashCode == -622460826 && str.equals(ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str.equals(ConstantUtils.RANK_TYPE_INCOME)) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            return this.f18025a.getString(R$string.fq_idol);
        }
        if (c != 1) {
            return c != 2 ? "" : this.f18025a.getString(R$string.fq_week_star_gift);
        }
        return this.f18025a.getString(R$string.fq_rich_man);
    }

    /* renamed from: a */
    public final void m4300a(View view, int i) {
        final View findViewById = view.findViewById(R$id.rl_left);
        int i2 = i * 2;
        IndexRankEntity indexRankEntity = this.f18026b.get(i2);
        String type = indexRankEntity.getType();
        ((TextView) view.findViewById(R$id.tv_left_title)).setText(m4292b(type));
        findViewById.setOnClickListener(new C5123a(type));
        List<String> avatars = indexRankEntity.getAvatars();
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.rv_left_avatars);
        recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: e.t.a.h.b.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return MyRankBannerAdapter.m4299a(findViewById, view2, motionEvent);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f18025a, 0, true);
        linearLayoutManager.setStackFromEnd(true);
        RankEnterAvatarsAdapter rankEnterAvatarsAdapter = new RankEnterAvatarsAdapter(R$layout.fq_item_layout_head_view_rank_enter);
        recyclerView.setAdapter(rankEnterAvatarsAdapter);
        recyclerView.setLayoutManager(linearLayoutManager);
        rankEnterAvatarsAdapter.bindToRecyclerView(recyclerView);
        rankEnterAvatarsAdapter.setNewData(avatars);
        View findViewById2 = view.findViewById(R$id.line);
        TextView textView = (TextView) view.findViewById(R$id.tv_right_title);
        final View findViewById3 = view.findViewById(R$id.rl_right);
        findViewById2.setBackgroundColor(ContextCompat.getColor(this.f18025a, R$color.fq_D9D9D9));
        int i3 = i2 + 1;
        if (i3 > this.f18026b.size() - 1) {
            findViewById2.setVisibility(8);
            findViewById3.setVisibility(8);
            return;
        }
        IndexRankEntity indexRankEntity2 = this.f18026b.get(i3);
        String type2 = indexRankEntity2.getType();
        textView.setText(m4292b(type2));
        findViewById2.setVisibility(0);
        findViewById3.setVisibility(0);
        findViewById3.setOnClickListener(new C5124b(type2));
        List<String> avatars2 = indexRankEntity2.getAvatars();
        RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R$id.rv_right_avatars);
        recyclerView2.setOnTouchListener(new View.OnTouchListener() { // from class: e.t.a.h.b.e
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return MyRankBannerAdapter.m4294b(findViewById3, view2, motionEvent);
            }
        });
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.f18025a, 0, true);
        linearLayoutManager2.setStackFromEnd(true);
        RankEnterAvatarsAdapter rankEnterAvatarsAdapter2 = new RankEnterAvatarsAdapter(R$layout.fq_item_layout_head_view_rank_enter);
        recyclerView2.setAdapter(rankEnterAvatarsAdapter2);
        recyclerView2.setLayoutManager(linearLayoutManager2);
        rankEnterAvatarsAdapter2.bindToRecyclerView(recyclerView2);
        rankEnterAvatarsAdapter2.setNewData(avatars2);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m4299a(View view, View view2, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        view.performClick();
        return false;
    }

    /* renamed from: a */
    public final int m4295a(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == -1309357992) {
            if (str.equals(ConstantUtils.RANK_TYPE_EXPENSE)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != -1184259671) {
            if (hashCode == -622460826 && str.equals(ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str.equals(ConstantUtils.RANK_TYPE_INCOME)) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            return 0;
        }
        if (c != 1) {
            return c != 2 ? 0 : 2;
        }
        return 1;
    }

    /* renamed from: a */
    public final ArrayList<String> m4301a() {
        List<IndexRankEntity> list = this.f18026b;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (IndexRankEntity indexRankEntity : this.f18026b) {
            arrayList.add(indexRankEntity.getType());
        }
        return arrayList;
    }
}
