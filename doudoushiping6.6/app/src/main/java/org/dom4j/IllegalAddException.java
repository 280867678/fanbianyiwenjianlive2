package org.dom4j;

/* loaded from: classes.dex */
public class IllegalAddException extends IllegalArgumentException {
    public IllegalAddException(String str) {
        super(str);
    }

    public IllegalAddException(AbstractC20395i iVar, AbstractC20441m mVar, String str) {
        super("The node \"" + mVar.toString() + "\" could not be added to the element \"" + iVar.getQualifiedName() + "\" because: " + str);
    }

    public IllegalAddException(AbstractC20368b bVar, AbstractC20441m mVar, String str) {
        super("The node \"" + mVar.toString() + "\" could not be added to the branch \"" + bVar.getName() + "\" because: " + str);
    }
}
