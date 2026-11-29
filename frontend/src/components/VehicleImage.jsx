import React, { useState, useEffect } from 'react';
import { Car } from 'lucide-react';

export function getGatewayImageUrl(url) {
  if (!url) return null;
  // Route through API Gateway if pointing to direct service port 8082
  if (url.startsWith('http://localhost:8082')) {
    return url.replace('http://localhost:8082', 'http://localhost:8080');
  }
  return url;
}

export default function VehicleImage({
  src,
  alt = 'Vehicle',
  className = '',
  style = {},
  placeholderStyle = {},
  size = 24,
  showLabel = true
}) {
  const [hasError, setHasError] = useState(false);
  const resolvedUrl = getGatewayImageUrl(src);

  useEffect(() => {
    setHasError(false);
  }, [src]);

  if (!resolvedUrl || hasError) {
    return (
      <div
        className={className}
        style={{
          width: '100%',
          height: '100%',
          minHeight: '100%',
          display: 'flex',
          flexDirection: 'column',
          alignItems: 'center',
          justifyContent: 'center',
          background: 'linear-gradient(135deg, rgba(30, 41, 59, 0.8) 0%, rgba(15, 23, 42, 0.95) 100%)',
          border: '1px solid rgba(255, 255, 255, 0.08)',
          color: 'var(--text-muted, #94a3b8)',
          borderRadius: style.borderRadius || '6px',
          boxSizing: 'border-box',
          ...placeholderStyle
        }}
      >
        <Car size={size} color="var(--accent-cyan, #38bdf8)" style={{ opacity: 0.7, marginBottom: showLabel ? '4px' : 0 }} />
        {showLabel && (
          <span style={{ fontSize: '0.7rem', fontWeight: 600, color: 'var(--text-muted, #94a3b8)', letterSpacing: '0.02em' }}>
            No image
          </span>
        )}
      </div>
    );
  }

  return (
    <img
      src={resolvedUrl}
      alt={alt}
      className={className}
      style={{
        width: '100%',
        height: '100%',
        objectFit: 'cover',
        display: 'block',
        ...style
      }}
      onError={() => setHasError(true)}
    />
  );
}
