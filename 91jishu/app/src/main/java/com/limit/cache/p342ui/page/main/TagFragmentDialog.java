package com.limit.cache.p342ui.page.main;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.dialog.BaseBottomSheetDialog;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.gyf.immersionbar.C5087h;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ExpandableItemAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesTag;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p392d.p393a.AbstractC6910g;
import p421f.p425s.C7168j;
import p421f.p425s.C7178t;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.C7271u;

/* renamed from: com.limit.cache.ui.page.main.TagFragmentDialog */
/* loaded from: classes.dex */
public final class TagFragmentDialog extends BaseBottomSheetDialog {

    /* renamed from: d */
    private final ArrayList<VideoTag> f23942d = new ArrayList<>();

    /* renamed from: e */
    private ExpandableItemAdapter f23943e;

    /* renamed from: com.limit.cache.ui.page.main.TagFragmentDialog$a */
    /* loaded from: classes.dex */
    public static final class C5833a extends AbstractC5471c<ListEntity<MoviesTag>> {
        C5833a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<MoviesTag> listEntity) {
            C7261l.m1863e(listEntity, "moviesTagListEntity");
            if (listEntity.getList() == null || listEntity.getList().size() == 0) {
                return;
            }
            TagFragmentDialog.this.m5981P(listEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.TagFragmentDialog$b */
    /* loaded from: classes.dex */
    public static final class C5834b extends GridLayoutManager.AbstractC0659c {

        /* renamed from: b */
        final /* synthetic */ GridLayoutManager f23946b;

        C5834b(GridLayoutManager gridLayoutManager) {
            this.f23946b = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0659c
        public int getSpanSize(int i) {
            ExpandableItemAdapter expandableItemAdapter = TagFragmentDialog.this.f23943e;
            boolean z = false;
            if (expandableItemAdapter != null && expandableItemAdapter.getItemViewType(i) == 1) {
                z = true;
            }
            if (z) {
                return 1;
            }
            return this.f23946b.m23885h3();
        }
    }

    /* renamed from: O */
    private final void m5982O() {
        AbstractC6910g<BaseEntity<ListEntity<MoviesTag>>> m7163c = C5482i.m7101b().m7163c();
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        m7163c.m2454k(C1477v.m20621f((RxAppCompatActivity) activity)).mo2376d(new C5833a(getActivity()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q */
    public static final void m5980Q(TagFragmentDialog tagFragmentDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        int selectedCount;
        C7261l.m1863e(tagFragmentDialog, "this$0");
        Objects.requireNonNull(view, "null cannot be cast to non-null type android.widget.CheckBox");
        CheckBox checkBox = (CheckBox) view;
        boolean isChecked = checkBox.isChecked();
        Object obj = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.limit.cache.bean.VideoTag");
        VideoTag videoTag = (VideoTag) obj;
        ArrayList<VideoTag> arrayList = tagFragmentDialog.f23942d;
        if (isChecked) {
            arrayList.add(videoTag);
        } else {
            arrayList.remove(videoTag);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<VideoTag> it = tagFragmentDialog.f23942d.iterator();
        while (it.hasNext()) {
            String id = it.next().getId();
            if (id != null) {
                linkedHashSet.add(id);
            }
        }
        if (linkedHashSet.size() > 10) {
            tagFragmentDialog.f23942d.remove(videoTag);
            C7271u.m1840a(linkedHashSet).remove(videoTag.getId());
            checkBox.setChecked(false);
            C1483z.m20581e(ApplicationC5344b.f22811h, tagFragmentDialog.getString(R.string.more_than_ten));
            return;
        }
        Object obj2 = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.limit.cache.bean.VideoTag");
        ((VideoTag) obj2).setSelected(isChecked);
        List data = baseQuickAdapter.getData();
        C7261l.m1864d(data, "adapter.data");
        for (Object obj3 : data) {
            if (obj3 instanceof VideoTag) {
                VideoTag videoTag2 = (VideoTag) obj3;
                if (C7261l.m1867a(videoTag2.getId(), videoTag.getId())) {
                    videoTag2.setSelected(isChecked);
                    Object obj4 = baseQuickAdapter.getData().get(baseQuickAdapter.getParentPosition(obj3));
                    Objects.requireNonNull(obj4, "null cannot be cast to non-null type com.limit.cache.bean.MoviesTag");
                    MoviesTag moviesTag = (MoviesTag) obj4;
                    if (videoTag2.isSelected()) {
                        if (!tagFragmentDialog.f23942d.contains(obj3)) {
                            tagFragmentDialog.f23942d.add(obj3);
                        }
                        selectedCount = moviesTag.getSelectedCount() + 1;
                    } else {
                        tagFragmentDialog.f23942d.remove(obj3);
                        selectedCount = moviesTag.getSelectedCount() - 1;
                    }
                    moviesTag.setSelectedCount(selectedCount);
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (VideoTag videoTag3 : tagFragmentDialog.f23942d) {
            String id2 = videoTag3.getId();
            if (id2 != null) {
                hashSet.add(id2);
            }
        }
        View view2 = null;
        if (hashSet.size() > 0) {
            View view3 = tagFragmentDialog.getView();
            ((Button) (view3 == null ? null : view3.findViewById(R$id.btnCommit))).setText("确认(" + hashSet.size() + ')');
            View view4 = tagFragmentDialog.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.btnCommit);
            }
            ((Button) view2).setClickable(true);
        } else {
            View view5 = tagFragmentDialog.getView();
            ((Button) (view5 == null ? null : view5.findViewById(R$id.btnCommit))).setText("确认");
            View view6 = tagFragmentDialog.getView();
            if (view6 != null) {
                view2 = view6.findViewById(R$id.btnCommit);
            }
            ((Button) view2).setClickable(false);
        }
        ExpandableItemAdapter expandableItemAdapter = tagFragmentDialog.f23943e;
        if (expandableItemAdapter == null) {
            return;
        }
        expandableItemAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public static final void m5978S(TagFragmentDialog tagFragmentDialog, View view) {
        C7261l.m1863e(tagFragmentDialog, "this$0");
        tagFragmentDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public static final void m5977T(TagFragmentDialog tagFragmentDialog, View view) {
        C7261l.m1863e(tagFragmentDialog, "this$0");
        tagFragmentDialog.m5971Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public static final void m5976U(TagFragmentDialog tagFragmentDialog, View view) {
        Collection<MultiItemEntity> data;
        C7261l.m1863e(tagFragmentDialog, "this$0");
        tagFragmentDialog.f23942d.clear();
        View view2 = tagFragmentDialog.getView();
        ((Button) (view2 == null ? null : view2.findViewById(R$id.btnCommit))).setText("确认");
        ExpandableItemAdapter expandableItemAdapter = tagFragmentDialog.f23943e;
        if (expandableItemAdapter != null) {
            if (expandableItemAdapter != null) {
                expandableItemAdapter.expandAll();
            }
            ExpandableItemAdapter expandableItemAdapter2 = tagFragmentDialog.f23943e;
            if (expandableItemAdapter2 != null && (data = expandableItemAdapter2.getData()) != null) {
                for (MultiItemEntity multiItemEntity : data) {
                    if (multiItemEntity instanceof VideoTag) {
                        ((VideoTag) multiItemEntity).setSelected(false);
                    }
                    if (multiItemEntity instanceof MoviesTag) {
                        ((MoviesTag) multiItemEntity).setSelectedCount(0);
                    }
                }
            }
            ExpandableItemAdapter expandableItemAdapter3 = tagFragmentDialog.f23943e;
            if (expandableItemAdapter3 == null) {
                return;
            }
            expandableItemAdapter3.notifyDataSetChanged();
        }
    }

    /* renamed from: Z */
    private final void m5971Z() {
        String m1967A;
        if (!NetworkUtils.isConnected(ApplicationC5344b.f22811h)) {
            return;
        }
        if (this.f23942d.isEmpty()) {
            C1483z.m20581e(getContext(), "请至少选择一个标签");
            return;
        }
        ExpandableItemAdapter expandableItemAdapter = this.f23943e;
        boolean z = false;
        if (expandableItemAdapter != null && expandableItemAdapter.getItemCount() == 0) {
            z = true;
        }
        if (z) {
            C1483z.m20581e(getContext(), "加载中....");
            m5982O();
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator<VideoTag> it = this.f23942d.iterator();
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
        int size = linkedHashSet2.size();
        String str = (String) C7168j.m1989v(linkedHashSet2);
        if (size > 1) {
            str = C7261l.m1857k(str, " 等标签");
        }
        FragmentActivity activity = getActivity();
        m1967A = C7178t.m1967A(linkedHashSet, ",", null, null, 0, null, null, 62, null);
        TagFilterActivity.m5990Q0(activity, str, m1967A);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.dialog.BaseBottomSheetDialog
    /* renamed from: M */
    public int mo5984M() {
        return super.mo5984M() - 300;
    }

    /* renamed from: P */
    public final void m5981P(ListEntity<MoviesTag> listEntity) {
        C7261l.m1863e(listEntity, "list");
        List<MoviesTag> list = listEntity.getList();
        C7261l.m1864d(list, "list.list");
        for (MoviesTag moviesTag : list) {
            moviesTag.setItemType(0);
            for (VideoTag videoTag : moviesTag.getTag_list()) {
                videoTag.setType(1);
                moviesTag.addSubItem(videoTag);
            }
        }
        this.f23943e = new ExpandableItemAdapter(list);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 4);
        gridLayoutManager.m23876q3(new C5834b(gridLayoutManager));
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.tagRv));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
        }
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.tagRv);
        }
        RecyclerView recyclerView2 = (RecyclerView) view2;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f23943e);
        }
        ExpandableItemAdapter expandableItemAdapter = this.f23943e;
        if (expandableItemAdapter != null) {
            expandableItemAdapter.expandAll();
        }
        ExpandableItemAdapter expandableItemAdapter2 = this.f23943e;
        if (expandableItemAdapter2 == null) {
            return;
        }
        expandableItemAdapter2.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.page.main.b1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view4, int i) {
                TagFragmentDialog.m5980Q(TagFragmentDialog.this, baseQuickAdapter, view4, i);
            }
        });
    }

    /* renamed from: R */
    public final void m5979R() {
        View view = getView();
        View view2 = null;
        ((TextView) (view == null ? null : view.findViewById(R$id.btnFinish))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                TagFragmentDialog.m5978S(TagFragmentDialog.this, view3);
            }
        });
        View view3 = getView();
        ((Button) (view3 == null ? null : view3.findViewById(R$id.btnCommit))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                TagFragmentDialog.m5977T(TagFragmentDialog.this, view4);
            }
        });
        View view4 = getView();
        if (view4 != null) {
            view2 = view4.findViewById(R$id.btnReset);
        }
        ((Button) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                TagFragmentDialog.m5976U(TagFragmentDialog.this, view5);
            }
        });
    }

    @Override // com.basics.frame.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.friend_dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.activity_tag, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        m5979R();
        C5087h.m8389r0(this).m8445E();
        m5982O();
    }
}
