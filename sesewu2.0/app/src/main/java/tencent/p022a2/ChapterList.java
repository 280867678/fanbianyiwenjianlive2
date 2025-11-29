package tencent.p022a2;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.qq.ssw6.R;
import java.util.List;
import tencent.p738x1.IChapter;

/* renamed from: tencent.a2.o */
/* loaded from: classes.dex */
public class ChapterList extends PopupWindow {

    /* renamed from: a */
    public Context f5309a;

    /* renamed from: b */
    public ListView f5310b;

    /* renamed from: c */
    public C0837b f5311c;

    /* renamed from: d */
    public List<IChapter> f5312d;

    /* renamed from: e */
    public int f5313e = -1;

    /* renamed from: f */
    public int f5314f;

    /* renamed from: g */
    public int f5315g;

    /* compiled from: ChapterList.java */
    /* renamed from: tencent.a2.o$b */
    /* loaded from: classes.dex */
    public class C0837b extends BaseAdapter {

        /* renamed from: a */
        public final int f5316a = Color.parseColor("#aeaca2");

        /* renamed from: b */
        public final int f5317b = Color.parseColor("#fa4613");

        /* compiled from: ChapterList.java */
        /* renamed from: tencent.a2.o$b$a */
        /* loaded from: classes.dex */
        public class C0838a {

            /* renamed from: a */
            public TextView f5318a;

            /* renamed from: b */
            public TextView f5319b;

            /* renamed from: c */
            public TextView f5320c;

            public C0838a(C0837b bVar, C0836a aVar) {
            }
        }

        public C0837b(C0836a aVar) {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<IChapter> list = ChapterList.this.f5312d;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ChapterList.this.f5312d.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2;
            C0838a aVar;
            if (view == null) {
                aVar = new C0838a(this, null);
                view2 = LayoutInflater.from(ChapterList.this.f5309a).inflate(R.layout.adapter_chapterlist, (ViewGroup) null);
                aVar.f5318a = (TextView) view2.findViewById(R.id.adapter_chapterList_index);
                aVar.f5319b = (TextView) view2.findViewById(R.id.adapter_chapterList_title);
                aVar.f5320c = (TextView) view2.findViewById(R.id.adapter_chapterList_progress);
                view2.setTag(aVar);
            } else {
                aVar = (C0838a) view.getTag();
                view2 = view;
            }
            IChapter bVar = ChapterList.this.f5312d.get(i);
            if (ChapterList.this.f5313e == i) {
                aVar.f5319b.setTextColor(this.f5317b);
                aVar.f5320c.setTextColor(-1);
                aVar.f5320c.setText("当前");
            } else {
                aVar.f5319b.setTextColor(-1);
                aVar.f5320c.setTextColor(this.f5316a);
                float f = 0.0f;
                if (ChapterList.this.f5314f > 0) {
                    f = bVar.mo1645a() / ChapterList.this.f5314f;
                    if (f > 1.0f) {
                        f = 1.0f;
                    }
                }
                aVar.f5320c.setText(((int) (f * 100.0f)) + "%");
            }
            aVar.f5318a.setText((i + 1) + "");
            aVar.f5319b.setText((bVar.getTitle() + "").trim());
            return view2;
        }
    }

    public ChapterList(Context context, int i, List<IChapter> list, int i2) {
        super(context);
        this.f5309a = context;
        this.f5315g = i;
        this.f5312d = list;
        this.f5314f = i2;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        int i3 = this.f5315g;
        int i4 = displayMetrics.widthPixels;
        this.f5310b = new ListView(this.f5309a);
        this.f5310b.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setContentView(this.f5310b);
        setWidth(i4);
        setHeight(i3);
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(R.style.HwTxtChapterMenuAnimation);
        setBackgroundDrawable(new ColorDrawable(Color.parseColor("#1c1c1a")));
        C0837b bVar = new C0837b(null);
        this.f5311c = bVar;
        this.f5310b.setAdapter((ListAdapter) bVar);
    }
}
