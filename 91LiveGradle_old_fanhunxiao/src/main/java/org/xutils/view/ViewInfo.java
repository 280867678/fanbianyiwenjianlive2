package org.xutils.view;

/* access modifiers changed from: package-private */
public final class ViewInfo {
    public int parentId;
    public int value;

    ViewInfo() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ViewInfo.class != obj.getClass()) {
            return false;
        }
        ViewInfo viewInfo = (ViewInfo) obj;
        if (this.value == viewInfo.value && this.parentId == viewInfo.parentId) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.value * 31) + this.parentId;
    }
}
