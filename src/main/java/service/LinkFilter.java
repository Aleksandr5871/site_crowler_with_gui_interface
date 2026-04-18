package service;

import java.net.URI;

public class LinkFilter {

    public boolean isValid(String link, String root) {
        if (link == null || link.isBlank()) {
            return false;
        }
        if (root == null || root.isBlank()) {
            return false;
        }
        if (link.matches(".*\\.(jpg|jpeg|png|gif|webp|pdf|zip|rar|7z|doc|docx|xls|xlsx)$")) {
            return false;
        }
        if (link.contains("#")) {
            return false;
        }

        if (link.contains("/extlink/")) {
            return false;
        }

        if (link.startsWith("mailto:") ||
                link.startsWith("tel:") ||
                link.startsWith("javascript:") ||
                link.startsWith("data:")) {
            return false;
        }

        try {
            URI linkUri = URI.create(link);
            URI rootUri = URI.create(root);

            String linkHost = linkUri.getHost();
            String rootHost = rootUri.getHost();

            if (linkHost == null || rootHost == null) {
                return false;
            }

            if (!linkHost.equalsIgnoreCase(rootHost)) {
                return false;
            }

            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
