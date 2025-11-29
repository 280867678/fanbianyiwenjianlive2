package e.t.a.h.b;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.ui.activity.home.RankingNewActivity;
import com.slzhibo.library.ui.adapter.RankEnterAvatarsAdapter;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.utils.ConstantUtils;
import e.t.a.h.f.k.l.d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MyRankBannerAdapter.java */
/* loaded from: classes2.dex */
public class i implements BGABanner.b<View, String> {

    /* renamed from: a  reason: collision with root package name */
    public Context f12233a;

    /* renamed from: b  reason: collision with root package name */
    public List<IndexRankEntity> f12234b;

    /* compiled from: MyRankBannerAdapter.java */
    /* loaded from: classes2.dex */
    public class a extends d {

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f12235d;

        public a(String str) {
            this.f12235d = str;
        }

        @Override // e.t.a.h.f.k.l.d
        public void a(View view) {
            Intent intent = new Intent(i.this.f12233a, RankingNewActivity.class);
            intent.putExtra(ConstantUtils.RESULT_FLAG, i.this.a(this.f12235d));
            intent.putStringArrayListExtra(ConstantUtils.RESULT_ITEM, i.this.a());
            i.this.f12233a.startActivity(intent);
        }
    }

    /* compiled from: MyRankBannerAdapter.java */
    /* loaded from: classes2.dex */
    public class b extends d {

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f12237d;

        public b(String str) {
            this.f12237d = str;
        }

        @Override // e.t.a.h.f.k.l.d
        public void a(View view) {
            Intent intent = new Intent(i.this.f12233a, RankingNewActivity.class);
            intent.putExtra(ConstantUtils.RESULT_FLAG, i.this.a(this.f12237d));
            intent.putStringArrayListExtra(ConstantUtils.RESULT_ITEM, i.this.a());
            i.this.f12233a.startActivity(intent);
        }
    }

    public i(List<IndexRankEntity> list, Context context) {
        this.f12233a = context;
        this.f12234b = list;
    }

    public static /* synthetic */ boolean b(View view, View view2, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        view.performClick();
        return false;
    }

    public void a(BGABanner bGABanner, View view, @Nullable String str, int i2) {
        a(view, i2);
    }

    public final String b(String str) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode == -1309357992) {
            if (str.equals(ConstantUtils.RANK_TYPE_EXPENSE)) {
                c2 = 1;
            }
            c2 = 65535;
        } else if (hashCode != -1184259671) {
            if (hashCode == -622460826 && str.equals(ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                c2 = 2;
            }
            c2 = 65535;
        } else {
            if (str.equals(ConstantUtils.RANK_TYPE_INCOME)) {
                c2 = 0;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            return this.f12233a.getString(R$string.fq_idol);
        }
        if (c2 != 1) {
            return c2 != 2 ? "" : this.f12233a.getString(R$string.fq_week_star_gift);
        }
        return this.f12233a.getString(R$string.fq_rich_man);
    }

    public final void a(View view, int i2) {
        final View findViewById = view.findViewById(R$id.rl_left);
        int i3 = i2 * 2;
        IndexRankEntity indexRankEntity = this.f12234b.get(i3);
        String type = indexRankEntity.getType();
        ((TextView) view.findViewById(R$id.tv_left_title)).setText(b(type));
        findViewById.setOnClickListener(new a(type));
        List<String> avatars = indexRankEntity.getAvatars();
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.rv_left_avatars);
        recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: e.t.a.h.b.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return i.a(findViewById, view2, motionEvent);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f12233a, 0, true);
        linearLayoutManager.setStackFromEnd(true);
        RankEnterAvatarsAdapter rankEnterAvatarsAdapter = new RankEnterAvatarsAdapter(R$layout.fq_item_layout_head_view_rank_enter);
        recyclerView.setAdapter(rankEnterAvatarsAdapter);
        recyclerView.setLayoutManager(linearLayoutManager);
        rankEnterAvatarsAdapter.bindToRecyclerView(recyclerView);
        rankEnterAvatarsAdapter.setNewData(avatars);
        View findViewById2 = view.findViewById(R$id.line);
        TextView textView = (TextView) view.findViewById(R$id.tv_right_title);
        final View findViewById3 = view.findViewById(R$id.rl_right);
        findViewById2.setBackgroundColor(ContextCompat.getColor(this.f12233a, R$color.fq_D9D9D9));
        int i4 = i3 + 1;
        if (i4 > this.f12234b.size() - 1) {
            findViewById2.setVisibility(8);
            findViewById3.setVisibility(8);
            return;
        }
        IndexRankEntity indexRankEntity2 = this.f12234b.get(i4);
        String type2 = indexRankEntity2.getType();
        textView.setText(b(type2));
        findViewById2.setVisibility(0);
        findViewById3.setVisibility(0);
        findViewById3.setOnClickListener(new b(type2));
        List<String> avatars2 = indexRankEntity2.getAvatars();
        RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R$id.rv_right_avatars);
        recyclerView2.setOnTouchListener(new View.OnTouchListener() { // from class: e.t.a.h.b.e
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return i.b(findViewById3, view2, motionEvent);
            }
        });
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.f12233a, 0, true);
        linearLayoutManager2.setStackFromEnd(true);
        RankEnterAvatarsAdapter rankEnterAvatarsAdapter2 = new RankEnterAvatarsAdapter(R$layout.fq_item_layout_head_view_rank_enter);
        recyclerView2.setAdapter(rankEnterAvatarsAdapter2);
        recyclerView2.setLayoutManager(linearLayoutManager2);
        rankEnterAvatarsAdapter2.bindToRecyclerView(recyclerView2);
        rankEnterAvatarsAdapter2.setNewData(avatars2);
    }

    public static /* synthetic */ boolean a(View view, View view2, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        view.performClick();
        return false;
    }

    public final int a(String str) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode == -1309357992) {
            if (str.equals(ConstantUtils.RANK_TYPE_EXPENSE)) {
                c2 = 1;
            }
            c2 = 65535;
        } else if (hashCode != -1184259671) {
            if (hashCode == -622460826 && str.equals(ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                c2 = 2;
            }
            c2 = 65535;
        } else {
            if (str.equals(ConstantUtils.RANK_TYPE_INCOME)) {
                c2 = 0;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            return 0;
        }
        if (c2 != 1) {
            return c2 != 2 ? 0 : 2;
        }
        return 1;
    }

    public final ArrayList<String> a() {
        List<IndexRankEntity> list = this.f12234b;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (IndexRankEntity indexRankEntity : this.f12234b) {
            arrayList.add(indexRankEntity.getType());
        }
        return arrayList;
    }
}
