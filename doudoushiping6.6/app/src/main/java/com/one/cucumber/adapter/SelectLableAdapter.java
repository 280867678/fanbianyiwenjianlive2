package com.one.cucumber.adapter;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.LabelSearch;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class SelectLableAdapter extends RecyclerView.Adapter<C8717b> implements View.OnClickListener {

    /* renamed from: c */
    private static long f28260c = 0;

    /* renamed from: d */
    private static final long f28261d = 300;

    /* renamed from: a */
    private ArrayList<LabelSearch> f28262a;

    /* renamed from: b */
    private int f28263b;

    /* renamed from: e */
    private AbstractC8716a f28264e;

    /* renamed from: com.one.cucumber.adapter.SelectLableAdapter$a */
    /* loaded from: classes4.dex */
    public interface AbstractC8716a {
        void itemClick(String str, Point point);
    }

    public SelectLableAdapter(ArrayList<LabelSearch> arrayList, int i) {
        this.f28262a = arrayList == null ? new ArrayList<>() : arrayList;
        this.f28263b = i;
    }

    /* renamed from: a */
    public void m41781a(ArrayList<LabelSearch> arrayList) {
        this.f28262a = arrayList;
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8717b onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_lable, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8717b(inflate);
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8717b bVar, int i) {
        bVar.f28265a.setText(this.f28262a.get(this.f28263b).getSubclass().get(i).getName());
        Drawable drawable = bVar.f28267c.getContext().getResources().getDrawable(C8607R.C8609drawable.shape_4_theme_bg);
        drawable = bVar.f28267c.getContext().getResources().getDrawable(C8607R.C8609drawable.shape_4_form_bg);
        if (!this.f28262a.get(this.f28263b).getSubclass().get(i).isSelected()) {
        }
        bVar.f28265a.setTextColor(bVar.f28265a.getResources().getColor(C8607R.color.dd_title));
        bVar.f28267c.setBackground(drawable);
        bVar.itemView.setTag(Integer.valueOf(i));
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<LabelSearch> arrayList = this.f28262a;
        if (arrayList == null || arrayList.get(this.f28263b) == null || this.f28262a.get(this.f28263b).getSubclass() == null) {
            return 0;
        }
        return this.f28262a.get(this.f28263b).getSubclass().size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f28264e != null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - f28260c > 300) {
                f28260c = currentTimeMillis;
                this.f28264e.itemClick(this.f28262a.get(this.f28263b).getSubclass().get(((Integer) view.getTag()).intValue()).getName(), new Point(this.f28263b, ((Integer) view.getTag()).intValue()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.SelectLableAdapter$b */
    /* loaded from: classes4.dex */
    public class C8717b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f28265a;

        /* renamed from: b */
        ImageView f28266b;

        /* renamed from: c */
        RelativeLayout f28267c;

        public C8717b(View view) {
            super(view);
            this.f28265a = (TextView) view.findViewById(C8607R.C8610id.tv_label);
            this.f28266b = (ImageView) view.findViewById(C8607R.C8610id.iv_mark);
            this.f28267c = (RelativeLayout) view.findViewById(C8607R.C8610id.f27768rl);
        }
    }

    public void setonItemClickListener(AbstractC8716a aVar) {
        this.f28264e = aVar;
    }
}
