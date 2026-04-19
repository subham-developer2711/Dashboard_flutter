class DashboardData {
  final int id;
  final String title;
  final double value;
  final String category;

  DashboardData({
    required this.id,
    required this.title,
    required this.value,
    required this.category,
  });

  factory DashboardData.fromJson(Map<String, dynamic> json) {
    return DashboardData(
      id: json['id'],
      title: json['title'],
      value: (json['value'] as num).toDouble(),
      category: json['category'],
    );
  }
}