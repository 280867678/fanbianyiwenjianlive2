package com.toad.jcchat.view;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.PinyinUtil;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.model.JCCoreUserData;
import com.toad.jcchat.C13465R;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p477jc.glide.Glide;
import p477jc.glide.request.RequestOptions;
import p477jc.slidebar.SlideBar;

/* loaded from: classes5.dex */
public class GroupAddMenberSelectMenberAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    Context f47764a;

    /* renamed from: c */
    AbstractC13950e f47766c;

    /* renamed from: d */
    SlideBar f47767d;

    /* renamed from: e */
    private LayoutInflater f47768e;

    /* renamed from: g */
    private AbstractC13750b f47770g;

    /* renamed from: h */
    private FooterData f47771h;

    /* renamed from: i */
    private Map<String, Integer> f47772i;

    /* renamed from: f */
    private List<JCCoreUserData> f47769f = new ArrayList();

    /* renamed from: b */
    SparseBooleanArray f47765b = new SparseBooleanArray();

    /* renamed from: com.toad.jcchat.view.GroupAddMenberSelectMenberAdapter$a */
    /* loaded from: classes5.dex */
    class C13748a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f47777a;

        /* renamed from: b */
        TextView f47778b;

        /* renamed from: c */
        TextView f47779c;

        /* renamed from: d */
        TextView f47780d;

        /* renamed from: e */
        ImageView f47781e;

        /* renamed from: f */
        ImageView f47782f;

        /* renamed from: g */
        RelativeLayout f47783g;

        /* renamed from: h */
        CheckBox f47784h;

        public C13748a(View view) {
            super(view);
            this.f47782f = (ImageView) view.findViewById(C13465R.C13468id.iv_online);
            TextView textView = (TextView) view.findViewById(C13465R.C13468id.tv_index);
            this.f47780d = textView;
            textView.setVisibility(8);
            this.f47777a = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f47778b = (TextView) view.findViewById(C13465R.C13468id.tv_line);
            this.f47779c = (TextView) view.findViewById(C13465R.C13468id.tv_chat);
            this.f47781e = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            this.f47784h = (CheckBox) view.findViewById(C13465R.C13468id.checkBox);
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C13465R.C13468id.layout_tem);
            this.f47783g = relativeLayout;
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupAddMenberSelectMenberAdapter.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C13748a aVar = C13748a.this;
                    JCCoreUserData b = GroupAddMenberSelectMenberAdapter.this.m25752b(aVar.getLayoutPosition());
                    if (b != null && b.getAllowGroup() == 1) {
                        C13748a aVar2 = C13748a.this;
                        if (GroupAddMenberSelectMenberAdapter.this.f47765b.get(aVar2.getLayoutPosition())) {
                            C13748a aVar3 = C13748a.this;
                            GroupAddMenberSelectMenberAdapter.this.f47765b.delete(aVar3.getLayoutPosition());
                        } else {
                            C13748a aVar4 = C13748a.this;
                            GroupAddMenberSelectMenberAdapter.this.f47765b.put(aVar4.getLayoutPosition(), true);
                        }
                        if (GroupAddMenberSelectMenberAdapter.this.f47770g != null) {
                            GroupAddMenberSelectMenberAdapter.this.f47770g.m25747a(C13748a.this.getLayoutPosition());
                        }
                        GroupAddMenberSelectMenberAdapter.this.f47766c.mo25605a();
                        GroupAddMenberSelectMenberAdapter.this.notifyDataSetChanged();
                    }
                }
            });
        }
    }

    /* renamed from: com.toad.jcchat.view.GroupAddMenberSelectMenberAdapter$b */
    /* loaded from: classes5.dex */
    public interface AbstractC13750b {
        /* renamed from: a */
        void m25747a(int i);
    }

    public GroupAddMenberSelectMenberAdapter(Context context, SlideBar slideBar, AbstractC13950e eVar) {
        this.f47764a = context;
        this.f47767d = slideBar;
        this.f47766c = eVar;
        this.f47768e = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public int m25758a() {
        SparseBooleanArray sparseBooleanArray = this.f47765b;
        if (sparseBooleanArray == null) {
            return 0;
        }
        return sparseBooleanArray.size();
    }

    /* renamed from: a */
    public int m25755a(String str) {
        if (this.f47772i.containsKey(str)) {
            return this.f47772i.get(str).intValue();
        }
        return -1;
    }

    /* renamed from: a */
    public String m25757a(int i) {
        JCCoreUserData b = m25752b(i);
        return b instanceof JCCoreUserData ? PinyinUtil.formatAlpha(b.getNickname()) : "";
    }

    /* renamed from: a */
    public void m25754a(List<JCCoreUserData> list) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                JCCoreUserData jCCoreUserData = list.get(size);
                jCCoreUserData.setIndex(PinyinUtil.formatAlpha(jCCoreUserData.getNickname()));
            }
            Collections.sort(list, new Comparator<JCCoreUserData>() { // from class: com.toad.jcchat.view.GroupAddMenberSelectMenberAdapter.1
                /* renamed from: a */
                public int compare(JCCoreUserData jCCoreUserData2, JCCoreUserData jCCoreUserData3) {
                    return jCCoreUserData2.getIndex().compareToIgnoreCase(jCCoreUserData3.getIndex());
                }
            });
            Collections.sort(list, new Comparator<JCCoreUserData>() { // from class: com.toad.jcchat.view.GroupAddMenberSelectMenberAdapter.2
                /* renamed from: a */
                public int compare(JCCoreUserData jCCoreUserData2, JCCoreUserData jCCoreUserData3) {
                    if (!jCCoreUserData2.getIndex().equals("#") || jCCoreUserData3.getIndex().equals("#")) {
                        return (jCCoreUserData2.getIndex().equals("#") || !jCCoreUserData3.getIndex().equals("#")) ? 0 : -1;
                    }
                    return 1;
                }
            });
            Collections.sort(this.f47769f, new Comparator<JCCoreUserData>() { // from class: com.toad.jcchat.view.GroupAddMenberSelectMenberAdapter.3
                /* renamed from: a */
                public int compare(JCCoreUserData jCCoreUserData2, JCCoreUserData jCCoreUserData3) {
                    if (!jCCoreUserData2.getIndex().equals(jCCoreUserData3.getIndex())) {
                        return 0;
                    }
                    String str = Tinode.TOPIC_USR_PREFIX + jCCoreUserData2.getTinodeIdEncode();
                    String str2 = Tinode.TOPIC_USR_PREFIX + jCCoreUserData3.getTinodeIdEncode();
                    boolean isTopicOnline = Cache.getTinode().isHasTopicOnline(str) ? Cache.getTinode().isTopicOnline(str) : jCCoreUserData2.getOnlineStatus() == 1;
                    boolean isTopicOnline2 = Cache.getTinode().isHasTopicOnline(str2) ? Cache.getTinode().isTopicOnline(str2) : jCCoreUserData3.getOnlineStatus() == 1;
                    if (!isTopicOnline2 || isTopicOnline) {
                        return isTopicOnline == isTopicOnline2 ? 0 : -1;
                    }
                    return 1;
                }
            });
            for (int i = 0; i < list.size(); i++) {
                Log.e("汉语排序:", "" + list.get(i).getNickname() + ConstantUtils.PLACEHOLDER_STR_ONE + list.get(i).getIndex());
            }
            this.f47772i = new HashMap();
            for (int size2 = list.size() - 1; size2 >= 0; size2 += -1) {
                Log.e("汉语排序:", "" + list.get(size2).getNickname() + ConstantUtils.PLACEHOLDER_STR_ONE + list.get(size2).getIndex());
                this.f47772i.put(list.get(size2).getIndex(), Integer.valueOf(size2 + 2));
            }
            String[] strArr = (String[]) this.f47772i.keySet().toArray(new String[0]);
            Arrays.sort(strArr, new Comparator<String>() { // from class: com.toad.jcchat.view.GroupAddMenberSelectMenberAdapter.4
                /* renamed from: a */
                public int compare(String str, String str2) {
                    if (str.equals("#") && !str2.equals("#")) {
                        return 1;
                    }
                    if (str.equals("#") || !str2.equals("#")) {
                        return str.compareToIgnoreCase(str2);
                    }
                    return -1;
                }
            });
            this.f47767d.setLetters(strArr);
            this.f47769f.clear();
            this.f47769f.addAll(list);
            notifyDataSetChanged();
        }
    }

    /* renamed from: b */
    public JCCoreUserData m25752b(int i) {
        if (i < 0 || i >= this.f47769f.size()) {
            return null;
        }
        return this.f47769f.get(i);
    }

    /* renamed from: b */
    public Long[] m25753b() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f47769f.size(); i++) {
            if (this.f47765b.get(i)) {
                arrayList.add(Long.valueOf(this.f47769f.get(i).getId()));
            }
        }
        return (Long[]) arrayList.toArray(new Long[arrayList.size()]);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<JCCoreUserData> list = this.f47769f;
        int i = 0;
        if (list == null || list.size() < 1) {
            return 0;
        }
        int size = this.f47769f.size();
        if (this.f47771h != null) {
            i = 1;
        }
        return size + i;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        TextView textView;
        if (viewHolder instanceof C13748a) {
            C13748a aVar = (C13748a) viewHolder;
            JCCoreUserData b = m25752b(i);
            JCCoreUserData jCCoreUserData = null;
            JCCoreUserData b2 = m25752b(i - 1);
            if (b2 instanceof JCCoreUserData) {
                jCCoreUserData = b2;
            }
            if (jCCoreUserData == null || !jCCoreUserData.getIndex().equalsIgnoreCase(b.getIndex())) {
                aVar.f47780d.setText(b.getIndex());
                aVar.f47780d.setVisibility(0);
            } else {
                aVar.f47780d.setVisibility(8);
            }
            aVar.f47777a.setText(JCCoreHttpInterface.isNull(b.getNickname()) ? b.getName() : b.getNickname());
            Tinode tinode = Cache.getTinode();
            if (tinode.isTopicOnline(Tinode.TOPIC_USR_PREFIX + b.getTinodeIdEncode())) {
                aVar.f47782f.setImageResource(C13465R.C13467drawable.jcchat_shape_icon_online);
                textView = aVar.f47778b;
                str = "在线";
            } else {
                aVar.f47782f.setImageResource(C13465R.C13467drawable.jcchat_shape_icon_offline);
                textView = aVar.f47778b;
                str = "离线";
            }
            textView.setText(str);
            if (b.getAllowGroup() == 1) {
                aVar.f47779c.setVisibility(8);
                aVar.f47784h.setVisibility(0);
                if (this.f47765b.get(i)) {
                    aVar.f47784h.setChecked(true);
                    Glide.with(this.f47764a).load(b.getLogo()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_right_circle)).into(aVar.f47781e);
                }
            } else {
                aVar.f47779c.setText("不允许");
                aVar.f47779c.setVisibility(0);
                aVar.f47784h.setVisibility(8);
            }
            aVar.f47784h.setChecked(false);
            Glide.with(this.f47764a).load(b.getLogo()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_right_circle)).into(aVar.f47781e);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return null;
        }
        return new C13748a(this.f47768e.inflate(C13465R.C13469layout.jcchat_item_groupcreate_selectmenber, viewGroup, false));
    }
}
