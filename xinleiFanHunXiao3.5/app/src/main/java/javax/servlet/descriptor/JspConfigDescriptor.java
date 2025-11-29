package javax.servlet.descriptor;

import java.util.Collection;

/* loaded from: classes11.dex */
public interface JspConfigDescriptor {
    Collection<JspPropertyGroupDescriptor> getJspPropertyGroups();

    Collection<TaglibDescriptor> getTaglibs();
}
