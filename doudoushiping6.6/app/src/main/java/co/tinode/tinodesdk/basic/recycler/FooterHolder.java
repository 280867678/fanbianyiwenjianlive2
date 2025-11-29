package co.tinode.tinodesdk.basic.recycler;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;

/* loaded from: classes2.dex */
public class FooterHolder extends RecyclerView.ViewHolder {
    private Context context;
    private LinearLayout footerLayout;
    private ProgressBar progressBar;
    private TextView textView;

    public FooterHolder(View view) {
        super(view);
        this.context = view.getContext();
        this.footerLayout = (LinearLayout) view.findViewById(C1908R.C1911id.load_layout);
        this.progressBar = (ProgressBar) view.findViewById(C1908R.C1911id.footer_progressbar);
        this.textView = (TextView) view.findViewById(C1908R.C1911id.footer_tip);
    }

    public void bindHolder(FooterData footerData) {
        if (footerData == null) {
            return;
        }
        if (footerData.isShowFooter()) {
            this.footerLayout.setVisibility(0);
            if (footerData.isShowProgressBar()) {
                this.progressBar.setVisibility(0);
            } else {
                this.progressBar.setVisibility(8);
            }
            this.textView.setText(footerData.getTitle());
            this.footerLayout.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tinodesdk.basic.recycler.FooterHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ClickUtil.isFastClick()) {
                    }
                }
            });
            return;
        }
        this.footerLayout.setVisibility(8);
    }
}
