package javax.xml.transform;

import java.util.Properties;

/* loaded from: classes.dex */
public interface Templates {
    Properties getOutputProperties();

    Transformer newTransformer() throws TransformerConfigurationException;
}
