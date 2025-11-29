package com.tencent.qcloud.tim.uikit.component.face;

import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.support.p025v4.view.PagerAdapter;
import android.support.p025v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.modules.chat.base.BaseInputFragment;
import com.tencent.qcloud.tim.uikit.utils.ScreenUtil;
import com.tencent.qcloud.tim.uikit.utils.SoftKeyBoardUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class FaceFragment extends BaseInputFragment implements View.OnClickListener {
    ArrayList<FaceGroup> customFaces;
    ArrayList<Emoji> emojiList;
    FaceGroupIcon faceFirstSetTv;
    LinearLayout faceGroup;
    EmojiIndicatorView faceIndicator;
    ViewPager faceViewPager;
    private OnEmojiClickListener listener;
    FaceGroupIcon mCurrentSelected;
    private RecentEmojiManager recentManager;
    ArrayList<Emoji> recentlyEmojiList;
    ArrayList<View> ViewPagerItems = new ArrayList<>();
    private int mCurrentGroupIndex = 0;
    private int columns = 7;
    private int rows = 3;
    private int vMargin = 0;

    /* loaded from: classes.dex */
    public interface OnEmojiClickListener {
        void onCustomFaceClick(int i, Emoji emoji);

        void onEmojiClick(Emoji emoji);

        void onEmojiDelete();
    }

    public static FaceFragment Instance() {
        FaceFragment faceFragment = new FaceFragment();
        faceFragment.setArguments(new Bundle());
        return faceFragment;
    }

    public void setListener(OnEmojiClickListener onEmojiClickListener) {
        this.listener = onEmojiClickListener;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        if (activity instanceof OnEmojiClickListener) {
            this.listener = (OnEmojiClickListener) activity;
        }
        this.recentManager = RecentEmojiManager.make(activity);
        super.onAttach(activity);
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        this.emojiList = FaceManager.getEmojiList();
        try {
            if (this.recentManager.getCollection(RecentEmojiManager.PREFERENCE_NAME) != null) {
                this.recentlyEmojiList = (ArrayList) this.recentManager.getCollection(RecentEmojiManager.PREFERENCE_NAME);
            } else {
                this.recentlyEmojiList = new ArrayList<>();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
        }
        super.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C4267R.C4270layout.fragment_face, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
        try {
            layoutParams.height = SoftKeyBoardUtil.getSoftKeyBoardHeight();
            inflate.setLayoutParams(layoutParams);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.faceViewPager = (ViewPager) inflate.findViewById(C4267R.C4269id.face_viewPager);
        this.faceIndicator = (EmojiIndicatorView) inflate.findViewById(C4267R.C4269id.face_indicator);
        this.faceFirstSetTv = (FaceGroupIcon) inflate.findViewById(C4267R.C4269id.face_first_set);
        this.faceGroup = (LinearLayout) inflate.findViewById(C4267R.C4269id.face_view_group);
        initViews();
        return inflate;
    }

    private void initViews() {
        initViewPager(this.emojiList, 7, 3);
        FaceGroupIcon faceGroupIcon = this.faceFirstSetTv;
        this.mCurrentSelected = faceGroupIcon;
        faceGroupIcon.setSelected(true);
        this.faceFirstSetTv.setOnClickListener(this);
        this.customFaces = FaceManager.getCustomFaceList();
        int pxByDp = ScreenUtil.getPxByDp(70.0f);
        for (int i = 0; i < this.customFaces.size(); i++) {
            final FaceGroup faceGroup = this.customFaces.get(i);
            FaceGroupIcon faceGroupIcon2 = new FaceGroupIcon(getActivity());
            faceGroupIcon2.setFaceTabIcon(faceGroup.getGroupIcon());
            faceGroupIcon2.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.component.face.FaceFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (FaceFragment.this.mCurrentSelected != view) {
                        FaceFragment.this.mCurrentGroupIndex = faceGroup.getGroupId();
                        ArrayList<Emoji> faces = faceGroup.getFaces();
                        FaceFragment.this.mCurrentSelected.setSelected(false);
                        FaceFragment.this.initViewPager(faces, faceGroup.getPageColumnCount(), faceGroup.getPageRowCount());
                        FaceFragment faceFragment = FaceFragment.this;
                        faceFragment.mCurrentSelected = (FaceGroupIcon) view;
                        faceFragment.mCurrentSelected.setSelected(true);
                    }
                }
            });
            this.faceGroup.addView(faceGroupIcon2, new LinearLayout.LayoutParams(pxByDp, -1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initViewPager(ArrayList<Emoji> arrayList, int i, int i2) {
        this.columns = i;
        this.rows = i2;
        if (arrayList.size() > 0) {
            this.vMargin = (SoftKeyBoardUtil.getSoftKeyBoardHeight() - (ScreenUtil.getPxByDp(60.0f) + (arrayList.get(0).getHeight() * i2))) / 4;
        }
        intiIndicator(arrayList);
        this.ViewPagerItems.clear();
        int pagerCount = getPagerCount(arrayList);
        for (int i3 = 0; i3 < pagerCount; i3++) {
            this.ViewPagerItems.add(getViewPagerItem(i3, arrayList));
        }
        this.faceViewPager.setAdapter(new FaceVPAdapter(this.ViewPagerItems));
        this.faceViewPager.setOnPageChangeListener(new ViewPager.AbstractC0467f() { // from class: com.tencent.qcloud.tim.uikit.component.face.FaceFragment.2
            int oldPosition = 0;

            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageScrollStateChanged(int i4) {
            }

            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageScrolled(int i4, float f, int i5) {
            }

            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageSelected(int i4) {
                FaceFragment.this.faceIndicator.playBy(this.oldPosition, i4);
                this.oldPosition = i4;
            }
        });
    }

    private void intiIndicator(ArrayList<Emoji> arrayList) {
        this.faceIndicator.init(getPagerCount(arrayList));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FaceGroupIcon faceGroupIcon;
        if (view.getId() == C4267R.C4269id.face_first_set && (faceGroupIcon = this.mCurrentSelected) != view) {
            this.mCurrentGroupIndex = 0;
            faceGroupIcon.setSelected(false);
            this.mCurrentSelected = (FaceGroupIcon) view;
            initViewPager(this.emojiList, 7, 3);
            this.mCurrentSelected.setSelected(true);
        }
    }

    private int getPagerCount(ArrayList<Emoji> arrayList) {
        int size = arrayList.size();
        int i = this.mCurrentGroupIndex > 0 ? 0 : 1;
        int i2 = this.columns;
        int i3 = this.rows;
        return size % ((i2 * i3) - i) == 0 ? size / ((i2 * i3) - i) : (size / ((i2 * i3) - i)) + 1;
    }

    private View getViewPagerItem(int i, ArrayList<Emoji> arrayList) {
        GridView gridView = (GridView) ((LayoutInflater) getActivity().getSystemService("layout_inflater")).inflate(C4267R.C4270layout.layout_face_grid, (ViewGroup) null).findViewById(C4267R.C4269id.chart_face_gv);
        final ArrayList arrayList2 = new ArrayList();
        int i2 = this.mCurrentGroupIndex > 0 ? 0 : 1;
        int i3 = this.columns;
        int i4 = this.rows;
        int i5 = ((i3 * i4) - i2) * i;
        int i6 = i + 1;
        arrayList2.addAll(arrayList.subList(i5, ((i3 * i4) - i2) * i6 > arrayList.size() ? arrayList.size() : i6 * ((this.columns * this.rows) - i2)));
        if (this.mCurrentGroupIndex == 0 && arrayList2.size() < (this.columns * this.rows) - i2) {
            for (int size = arrayList2.size(); size < (this.columns * this.rows) - i2; size++) {
                arrayList2.add(null);
            }
        }
        if (this.mCurrentGroupIndex == 0) {
            Emoji emoji = new Emoji();
            emoji.setIcon(BitmapFactory.decodeResource(getResources(), C4267R.C4268drawable.face_delete));
            arrayList2.add(emoji);
        }
        gridView.setAdapter((ListAdapter) new FaceGVAdapter(arrayList2, getActivity()));
        gridView.setNumColumns(this.columns);
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.tencent.qcloud.tim.uikit.component.face.FaceFragment.3
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i7, long j) {
                if (FaceFragment.this.mCurrentGroupIndex > 0) {
                    FaceFragment.this.listener.onCustomFaceClick(FaceFragment.this.mCurrentGroupIndex, (Emoji) arrayList2.get(i7));
                } else if (i7 == (FaceFragment.this.columns * FaceFragment.this.rows) - 1) {
                    if (FaceFragment.this.listener != null) {
                        FaceFragment.this.listener.onEmojiDelete();
                    }
                } else if (FaceFragment.this.listener != null) {
                    FaceFragment.this.listener.onEmojiClick((Emoji) arrayList2.get(i7));
                }
            }
        });
        return gridView;
    }

    private void insertToRecentList(Emoji emoji) {
        if (emoji == null) {
            return;
        }
        if (this.recentlyEmojiList.contains(emoji)) {
            this.recentlyEmojiList.set(this.recentlyEmojiList.indexOf(emoji), this.recentlyEmojiList.get(0));
            this.recentlyEmojiList.set(0, emoji);
            return;
        }
        int size = this.recentlyEmojiList.size();
        int i = this.rows;
        int i2 = this.columns;
        if (size == (i * i2) - 1) {
            this.recentlyEmojiList.remove((i * i2) - 2);
        }
        this.recentlyEmojiList.add(0, emoji);
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        try {
            this.recentManager.putCollection(RecentEmojiManager.PREFERENCE_NAME, this.recentlyEmojiList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class FaceGVAdapter extends BaseAdapter {
        private List<Emoji> list;
        private Context mContext;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public FaceGVAdapter(List<Emoji> list, Context context) {
            this.list = list;
            this.mContext = context;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.list.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.list.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            ViewHolder viewHolder;
            Emoji emoji = this.list.get(i);
            if (view == null) {
                ViewHolder viewHolder2 = new ViewHolder();
                View inflate = LayoutInflater.from(this.mContext).inflate(C4267R.C4270layout.item_face, (ViewGroup) null);
                viewHolder2.f19038iv = (ImageView) inflate.findViewById(C4267R.C4269id.face_image);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewHolder2.f19038iv.getLayoutParams();
                if (emoji != null) {
                    layoutParams.width = emoji.getWidth();
                    layoutParams.height = emoji.getHeight();
                }
                if (i / FaceFragment.this.columns == 0) {
                    layoutParams.setMargins(0, FaceFragment.this.vMargin, 0, 0);
                } else if (FaceFragment.this.rows == 2) {
                    layoutParams.setMargins(0, FaceFragment.this.vMargin, 0, 0);
                } else if (i / FaceFragment.this.columns < FaceFragment.this.rows - 1) {
                    layoutParams.setMargins(0, FaceFragment.this.vMargin, 0, FaceFragment.this.vMargin);
                } else {
                    layoutParams.setMargins(0, 0, 0, FaceFragment.this.vMargin);
                }
                viewHolder2.f19038iv.setLayoutParams(layoutParams);
                inflate.setTag(viewHolder2);
                viewHolder = viewHolder2;
                view = inflate;
            } else {
                viewHolder = (ViewHolder) view.getTag();
            }
            if (emoji != null) {
                viewHolder.f19038iv.setImageBitmap(emoji.getIcon());
            }
            return view;
        }

        /* loaded from: classes.dex */
        class ViewHolder {

            /* renamed from: iv */
            ImageView f19038iv;

            ViewHolder() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class FaceVPAdapter extends PagerAdapter {
        private List<View> views;

        @Override // android.support.p025v4.view.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public FaceVPAdapter(List<View> list) {
            this.views = list;
        }

        @Override // android.support.p025v4.view.PagerAdapter
        public void destroyItem(View view, int i, Object obj) {
            ((ViewPager) view).removeView((View) obj);
        }

        @Override // android.support.p025v4.view.PagerAdapter
        public int getCount() {
            return this.views.size();
        }

        @Override // android.support.p025v4.view.PagerAdapter
        public Object instantiateItem(View view, int i) {
            ((ViewPager) view).addView(this.views.get(i));
            return this.views.get(i);
        }
    }
}
