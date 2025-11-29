package org.fourthline.cling.model.resource;

import java.net.URI;
import java.util.List;
import org.fourthline.cling.model.ExpirationDetails;

public class Resource<M> {
    private M model;
    private URI pathQuery;

    public void maintain(List<Runnable> list, ExpirationDetails expirationDetails) {
    }

    public void shutdown() {
    }

    public Resource(URI uri, M m) {
        try {
            this.pathQuery = new URI(null, null, uri.getPath(), uri.getQuery(), null);
            this.model = m;
            if (m == null) {
                throw new IllegalArgumentException("Model instance must not be null");
            }
        } catch (URI uri2) {
            throw new RuntimeException(uri2);
        }
    }

    public URI getPathQuery() {
        return this.pathQuery;
    }

    public M getModel() {
        return this.model;
    }

    public boolean matches(URI uri) {
        return uri.equals(getPathQuery());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (getClass() == obj.getClass()) {
                return getPathQuery().equals(((Resource) obj).getPathQuery()) != null;
            }
        }
        return false;
    }

    public int hashCode() {
        return getPathQuery().hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(getClass().getSimpleName());
        stringBuilder.append(") URI: ");
        stringBuilder.append(getPathQuery());
        return stringBuilder.toString();
    }
}
