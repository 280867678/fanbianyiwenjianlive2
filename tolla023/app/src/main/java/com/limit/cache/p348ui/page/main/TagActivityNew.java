package com.limit.cache.p348ui.page.main;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.gyf.immersionbar.C5160h;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ExpandableItemAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesTag;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p430s.C7510j;
import p426f.p430s.C7520t;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.TagActivityNew */
/* loaded from: classes.dex */
public final class TagActivityNew extends BaseActivity {

    /* renamed from: u */
    private final ArrayList<VideoTag> f24556u = new ArrayList<>();

    /* renamed from: v */
    private ExpandableItemAdapter f24557v;

    /* renamed from: com.limit.cache.ui.page.main.TagActivityNew$a */
    /* loaded from: classes.dex */
    public static final class C6109a extends AbstractC5583c<ListEntity<MoviesTag>> {
        C6109a() {
            super(TagActivityNew.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<MoviesTag> listEntity) {
            C7603l.m1980e(listEntity, "moviesTagListEntity");
            if (listEntity.getList() == null || listEntity.getList().size() == 0) {
                return;
            }
            TagActivityNew.this.m6286S0(listEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.TagActivityNew$b */
    /* loaded from: classes.dex */
    public static final class C6110b extends GridLayoutManager.AbstractC0659c {

        /* renamed from: b */
        final /* synthetic */ GridLayoutManager f24560b;

        C6110b(GridLayoutManager gridLayoutManager) {
            this.f24560b = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0659c
        public int getSpanSize(int i) {
            ExpandableItemAdapter expandableItemAdapter = TagActivityNew.this.f24557v;
            if (expandableItemAdapter == null) {
                C7603l.m1968q("eAdapter");
                throw null;
            } else if (expandableItemAdapter.getItemViewType(i) != 1) {
                return this.f24560b.m24920h3();
            } else {
                return 1;
            }
        }
    }

    /* renamed from: R0 */
    private final void m6287R0() {
        C5594i.m7839b().m7916c().m2583k(C1493w.m21634f(this)).mo2505d(new C6109a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T0 */
    public static final void m6285T0(TagActivityNew tagActivityNew, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        int selectedCount;
        C7603l.m1980e(tagActivityNew, "this$0");
        Objects.requireNonNull(view, "null cannot be cast to non-null type android.widget.CheckBox");
        CheckBox checkBox = (CheckBox) view;
        boolean isChecked = checkBox.isChecked();
        Object obj = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.limit.cache.bean.VideoTag");
        VideoTag videoTag = (VideoTag) obj;
        ArrayList<VideoTag> arrayList = tagActivityNew.f24556u;
        if (isChecked) {
            arrayList.add(videoTag);
        } else {
            arrayList.remove(videoTag);
        }
        if (tagActivityNew.f24556u.size() > 10) {
            tagActivityNew.f24556u.remove(videoTag);
            checkBox.setChecked(false);
            C1467b0.m21713e(ApplicationC5437b.f23061h, tagActivityNew.getString(R.string.more_than_ten));
            return;
        }
        Object obj2 = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.limit.cache.bean.VideoTag");
        ((VideoTag) obj2).setSelected(isChecked);
        List data = baseQuickAdapter.getData();
        C7603l.m1981d(data, "adapter.data");
        for (Object obj3 : data) {
            if (obj3 instanceof VideoTag) {
                VideoTag videoTag2 = (VideoTag) obj3;
                if (C7603l.m1984a(videoTag2.getId(), videoTag.getId())) {
                    videoTag2.setSelected(isChecked);
                    Object obj4 = baseQuickAdapter.getData().get(baseQuickAdapter.getParentPosition(obj3));
                    Objects.requireNonNull(obj4, "null cannot be cast to non-null type com.limit.cache.bean.MoviesTag");
                    MoviesTag moviesTag = (MoviesTag) obj4;
                    if (videoTag2.isSelected()) {
                        if (!tagActivityNew.f24556u.contains(obj3)) {
                            tagActivityNew.f24556u.add(obj3);
                        }
                        selectedCount = moviesTag.getSelectedCount() + 1;
                    } else {
                        tagActivityNew.f24556u.remove(obj3);
                        selectedCount = moviesTag.getSelectedCount() - 1;
                    }
                    moviesTag.setSelectedCount(selectedCount);
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (VideoTag videoTag3 : tagActivityNew.f24556u) {
            String id = videoTag3.getId();
            if (id != null) {
                hashSet.add(id);
            }
        }
        if (hashSet.size() > 0) {
            int i2 = R$id.btnCommit;
            ((Button) tagActivityNew.findViewById(i2)).setText("确认(" + hashSet.size() + ')');
            ((Button) tagActivityNew.findViewById(i2)).setClickable(true);
        } else {
            int i3 = R$id.btnCommit;
            ((Button) tagActivityNew.findViewById(i3)).setText("确认");
            ((Button) tagActivityNew.findViewById(i3)).setClickable(false);
        }
        ExpandableItemAdapter expandableItemAdapter = tagActivityNew.f24557v;
        if (expandableItemAdapter == null) {
            C7603l.m1968q("eAdapter");
            throw null;
        }
        expandableItemAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public static final void m6283V0(TagActivityNew tagActivityNew, View view) {
        C7603l.m1980e(tagActivityNew, "this$0");
        tagActivityNew.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public static final void m6282W0(TagActivityNew tagActivityNew, View view) {
        C7603l.m1980e(tagActivityNew, "this$0");
        tagActivityNew.m6276c1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final void m6281X0(TagActivityNew tagActivityNew, View view) {
        C7603l.m1980e(tagActivityNew, "this$0");
        tagActivityNew.f24556u.clear();
        int i = R$id.btnCommit;
        ((Button) tagActivityNew.findViewById(i)).setText("确认");
        ((Button) tagActivityNew.findViewById(i)).setClickable(false);
        ExpandableItemAdapter expandableItemAdapter = tagActivityNew.f24557v;
        if (expandableItemAdapter == null) {
            C7603l.m1968q("eAdapter");
            throw null;
        } else if (expandableItemAdapter == null) {
            C7603l.m1968q("eAdapter");
            throw null;
        } else {
            Collection<MultiItemEntity> data = expandableItemAdapter.getData();
            C7603l.m1981d(data, "eAdapter.data");
            for (MultiItemEntity multiItemEntity : data) {
                if (multiItemEntity instanceof VideoTag) {
                    ((VideoTag) multiItemEntity).setSelected(false);
                }
                if (multiItemEntity instanceof MoviesTag) {
                    ((MoviesTag) multiItemEntity).setSelectedCount(0);
                }
            }
            ExpandableItemAdapter expandableItemAdapter2 = tagActivityNew.f24557v;
            if (expandableItemAdapter2 == null) {
                C7603l.m1968q("eAdapter");
                throw null;
            }
            expandableItemAdapter2.notifyDataSetChanged();
        }
    }

    /* renamed from: c1 */
    private final void m6276c1() {
        String m2083C;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator<VideoTag> it = this.f24556u.iterator();
        while (it.hasNext()) {
            VideoTag next = it.next();
            String id = next.getId();
            if (id != null) {
                linkedHashSet.add(id);
            }
            String title = next.getTitle();
            if (title != null) {
                linkedHashSet2.add(title);
            }
        }
        Intent intent = new Intent();
        int size = linkedHashSet.size();
        String str = (String) C7510j.m2108x(linkedHashSet2);
        if (size > 0) {
            str = C7603l.m1974k(str, " 等标签");
        }
        intent.putExtra("title", str);
        m2083C = C7520t.m2083C(linkedHashSet, ",", null, null, 0, null, null, 62, null);
        intent.putExtra("ids", m2083C);
        intent.setClass(this, TagResultActivity.class);
        startActivity(intent);
    }

    /* renamed from: S0 */
    public final void m6286S0(ListEntity<MoviesTag> listEntity) {
        C7603l.m1980e(listEntity, "list");
        List<MoviesTag> list = listEntity.getList();
        C7603l.m1981d(list, "list.list");
        for (MoviesTag moviesTag : list) {
            moviesTag.setItemType(0);
            for (VideoTag videoTag : moviesTag.getTag_list()) {
                videoTag.setType(1);
                moviesTag.addSubItem(videoTag);
            }
        }
        this.f24557v = new ExpandableItemAdapter(list);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 4);
        gridLayoutManager.m24911q3(new C6110b(gridLayoutManager));
        int i = R$id.tagRv;
        ((RecyclerView) findViewById(i)).setLayoutManager(gridLayoutManager);
        ExpandableItemAdapter expandableItemAdapter = this.f24557v;
        if (expandableItemAdapter == null) {
            C7603l.m1968q("eAdapter");
            throw null;
        }
        expandableItemAdapter.bindToRecyclerView((RecyclerView) findViewById(i));
        ExpandableItemAdapter expandableItemAdapter2 = this.f24557v;
        if (expandableItemAdapter2 == null) {
            C7603l.m1968q("eAdapter");
            throw null;
        }
        expandableItemAdapter2.expandAll();
        ExpandableItemAdapter expandableItemAdapter3 = this.f24557v;
        if (expandableItemAdapter3 == null) {
            C7603l.m1968q("eAdapter");
            throw null;
        }
        expandableItemAdapter3.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.page.main.h1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                TagActivityNew.m6285T0(TagActivityNew.this, baseQuickAdapter, view, i2);
            }
        });
    }

    /* renamed from: U0 */
    public final void m6284U0() {
        ((TextView) findViewById(R$id.btnFinish)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagActivityNew.m6283V0(TagActivityNew.this, view);
            }
        });
        ((Button) findViewById(R$id.btnCommit)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagActivityNew.m6282W0(TagActivityNew.this, view);
            }
        });
        ((Button) findViewById(R$id.btnReset)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagActivityNew.m6281X0(TagActivityNew.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tag);
        m6284U0();
        C5160h.m9301q0(this).m9308n(false).m9355E();
        m6287R0();
    }
}
