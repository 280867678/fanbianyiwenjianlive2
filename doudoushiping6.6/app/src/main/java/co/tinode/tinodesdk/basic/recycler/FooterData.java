package co.tinode.tinodesdk.basic.recycler;

/* loaded from: classes2.dex */
public class FooterData {
    private boolean isShowFooter;
    private boolean isShowProgressBar;
    private String title;

    public FooterData() {
    }

    public FooterData(boolean z, boolean z2, String str) {
        this.isShowFooter = z;
        this.isShowProgressBar = z2;
        this.title = str;
    }

    public boolean isShowFooter() {
        return this.isShowFooter;
    }

    public void setShowFooter(boolean z) {
        this.isShowFooter = z;
    }

    public boolean isShowProgressBar() {
        return this.isShowProgressBar;
    }

    public void setShowProgressBar(boolean z) {
        this.isShowProgressBar = z;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
