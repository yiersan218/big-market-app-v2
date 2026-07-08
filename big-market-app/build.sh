# 普通镜像构建，随系统版本构建 amd/arm
docker build -t yiersan218/big-market-app:5.1 -f ./Dockerfile .

# 兼容 amd、arm 构建镜像
# docker buildx build --load --platform liunx/amd64,linux/arm64 -t yiersan218/big-market-app:1.0 -f ./Dockerfile . --push
